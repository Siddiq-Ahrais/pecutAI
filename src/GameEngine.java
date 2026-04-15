import java.util.List;
import java.util.Scanner;

public class GameEngine {
    private Player player;
    private World world;
    private TimeSystem timeSystem;
    private Scanner scanner;
    private boolean gameRunning;
    private GuildNPC liaNPC;
    private InnNPC hanaINN;
    private InnNPC righeardINN;

    public GameEngine(Player player) {
        this.player = player;
        this.world = new World();
        this.timeSystem = new TimeSystem();
        this.scanner = new Scanner(System.in);
        this.gameRunning = true;
        this.liaNPC = new GuildNPC("Lia", "Guild Master", Location.KINGDOM, this.scanner);
        this.hanaINN = new InnNPC("Hana", "Innkeeper", Location.VILLAGE, 100, this.scanner);
        this.righeardINN = new InnNPC("Righeard", "Innkeeper", Location.KINGDOM, 150, this.scanner);
    }

    public void start() {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO THE ADVENTURE REALM      ║");
        System.out.println("╚═════════════════════════════════════════╝");
        System.out.println("\nYou wake up in the slums at midnight...");
        
        mainGameLoop();
    }

    private void mainGameLoop() {
        while (gameRunning) {
            displayDashboard();
            displayMainMenu();

            System.out.print("\nChoose action (1-6): ");
            int choice = 0;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("Error reading input. Please enter a number between 1-6.");
                try {
                    scanner.nextLine(); // clear buffer
                } catch (Exception ex) {
                    System.out.println("Fatal error: Input stream corrupted. Game ending.");
                    gameRunning = false;
                    break;
                }
                continue;
            }

            switch (choice) {
                case 1:
                    explore();
                    break;
                case 2:
                    travel();
                    break;
                case 3:
                    visitLocation();
                    break;
                case 4:
                    viewInventory();
                    break;
                case 5:
                    sleep();
                    break;
                case 6:
                    quitGame();
                    break;
                default:
                    System.out.println("Invalid action! Please choose 1-6.");
                    continue;
            }

            if (!player.isAlive()) {
                System.out.println("\n╔═════════════════════════════════════════╗");
                System.out.println("║         YOU HAVE BEEN DEFEATED          ║");
                System.out.println("╚═════════════════════════════════════════╝");
                gameRunning = false;
            }
        }
        scanner.close();
    }

    private void displayDashboard() {
        System.out.println("\n" + player.getDashboard(timeSystem));
    }

    private void displayMainMenu() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("1. Explore Current Location");
        System.out.println("2. Travel to Another Location");
        System.out.println("3. Visit Location (Building)");
        System.out.println("4. View Inventory");
        System.out.println("5. Sleep (Restore Health & Energy)");
        System.out.println("6. Quit Game");
        System.out.println("════════════════════════════════════");
    }

    private void explore() {
        System.out.println("\nExploring " + player.getCurrentLocation().getName() + "...");
        
        Character enemy = world.spawnEnemy(player.getCurrentLocation(), timeSystem);
        
        if (enemy != null) {
            System.out.println("A wild " + enemy.getName() + " appeared!");
            
            System.out.print("Fight? (y/n): ");
            String choice = "";
            try {
                choice = scanner.nextLine().toLowerCase();
            } catch (Exception e) {
                choice = "n";
            }
            
            if (choice.equals("y")) {
                CombatSystem combat = new CombatSystem(player, enemy, scanner);
                combat.startBattle();
                
                if (player.isAlive()) {
                    System.out.println("\nVictory! You gained experience and some money.");
                    // Record monster kill and give drops
                    String monsterType = enemy.getName();
                    player.recordMonsterKill(monsterType);
                    
                    Item drop = world.getMonsterDrop(monsterType);
                    if (drop != null) {
                        player.addItemToInventory(drop);
                        System.out.println("You obtained: " + drop.getDisplayName());
                    }
                    
                    player.addMoney(new Money(100));
                    player.restoreEnergy(5);
                } else {
                    System.out.println("\nYou were defeated!");
                }
            } else {
                System.out.println("You fled from the " + enemy.getName() + "!");
            }
        } else {
            System.out.println("Nothing to encounter here...");
        }
        
        timeSystem.incrementAction();
    }

    private void travel() {
        Location currentLoc = player.getCurrentLocation();
        List<Location> available = MapSystem.getConnectedLocations(currentLoc);
        
        if (available.isEmpty()) {
            System.out.println("You cannot travel from here!");
            return;
        }

        System.out.println("\n════════════════════════════════════");
        System.out.println("Available locations from " + currentLoc.getName() + ":");
        System.out.println("════════════════════════════════════");
        for (int i = 0; i < available.size(); i++) {
            System.out.println((i + 1) + ". " + available.get(i).getName());
        }
        System.out.println("════════════════════════════════════");

        if (currentLoc == Location.OCEAN) {
            System.out.println("\nNote: To reach ISLAND, you need a ship ticket (2 silver) or a ship.");
        }

        System.out.print("\nChoose destination (1-" + available.size() + "): ");
        int choice = 0;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid input!");
            scanner.nextLine();
            return;
        }

        if (choice >= 1 && choice <= available.size()) {
            Location destination = available.get(choice - 1);

            if (destination == Location.ISLAND && currentLoc == Location.OCEAN) {
                Money ticketPrice = new Money();
                ticketPrice.addSilver(2);
                
                if (!player.getMoney().canAfford(ticketPrice)) {
                    System.out.println("You don't have enough money for a ship ticket (2 silver)!");
                    System.out.println("Current money: " + player.getMoney().getFormattedString());
                    return;
                }

                System.out.print("Purchase ship ticket for 2 silver? (y/n): ");
                String confirm = "";
                try {
                    confirm = scanner.nextLine().toLowerCase();
                } catch (Exception e) {
                    System.out.println("Error reading input!");
                    return;
                }
                if (confirm.equals("y")) {
                    player.spendMoney(ticketPrice);
                    System.out.println("You purchased a ship ticket!");
                } else {
                    return;
                }
            }

            player.setCurrentLocation(destination);
            world.displayLocationInfo(destination);
            System.out.println("You have traveled to " + destination.getName() + "!");
            System.out.println("You arrive at: " + MapSystem.getCheckpointName(destination));
            timeSystem.incrementAction();
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private void visitLocation() {
        Location currentLoc = player.getCurrentLocation();

        if (currentLoc == Location.KINGDOM) {
            visitKingdom();
        } else if (currentLoc == Location.VILLAGE) {
            visitVillage();
        } else {
            System.out.println("There are no buildings to visit here.");
        }
    }

    private void visitKingdom() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("Kingdom Buildings & Services:");
        System.out.println("════════════════════════════════════");
        System.out.println("1. Guild Office");
        System.out.println("2. Inn");
        System.out.println("3. Cathedral");
        System.out.println("4. Castle");
        System.out.println("5. Teleporter (Fast Travel)");
        System.out.println("6. Leave");
        System.out.println("════════════════════════════════════");

        System.out.print("Choose location (1-6): ");
        int choice = 0;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error reading input!");
            try {
                scanner.nextLine();
            } catch (Exception ex) {}
            return;
        }

        switch (choice) {
            case 1:
                visitGuildOffice();
                break;
            case 2:
                visitKingdomInn();
                break;
            case 3:
                visitCathedral();
                break;
            case 4:
                visitCastle();
                break;
            case 5:
                useTeleporter();
                break;
            case 6:
                System.out.println("You leave the building.");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void visitVillage() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("Village Buildings:");
        System.out.println("════════════════════════════════════");
        System.out.println("1. Inn");
        System.out.println("2. Guild Bar");
        System.out.println("3. Leave");
        System.out.println("════════════════════════════════════");

        System.out.print("Choose location (1-3): ");
        int choice = 0;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error reading input!");
            try {
                scanner.nextLine();
            } catch (Exception ex) {}
            return;
        }

        switch (choice) {
            case 1:
                visitVillageInn();
                break;
            case 2:
                visitGuildBar();
                break;
            case 3:
                System.out.println("You leave the building.");
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void useTeleporter() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("MYSTICAL TELEPORTER");
        System.out.println("════════════════════════════════════");
        System.out.println("Welcome to the kingdom's teleportation network!");
        System.out.println("You can teleport to any major location (except Island and Slums).");
        System.out.println("");

        Location[] teleportLocations = MapSystem.getTeleportLocations();
        System.out.println("Available Destinations:");
        System.out.println("════════════════════════════════════");
        for (int i = 0; i < teleportLocations.length; i++) {
            System.out.println((i + 1) + ". " + teleportLocations[i].getName());
        }
        System.out.println((teleportLocations.length + 1) + ". Cancel");
        System.out.println("════════════════════════════════════");

        System.out.print("Choose destination (1-" + (teleportLocations.length + 1) + "): ");
        int choice = 0;
        try {
            choice = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error reading input!");
            try {
                scanner.nextLine();
            } catch (Exception ex) {}
            return;
        }

        if (choice >= 1 && choice < teleportLocations.length + 1) {
            Location destination = teleportLocations[choice - 1];
            if (destination == player.getCurrentLocation()) {
                System.out.println("You are already here!");
                return;
            }
            
            System.out.println("\nA shimmering portal opens before you...");
            System.out.println("You step through and are transported instantly!");
            player.setCurrentLocation(destination);
            System.out.println("\nYou arrive at: " + MapSystem.getCheckpointName(destination));
            world.displayLocationInfo(destination);
            timeSystem.incrementAction();
        } else if (choice == teleportLocations.length + 1) {
            System.out.println("You step back from the teleporter.");
        } else {
            System.out.println("Invalid choice!");
        }
    }

    private void visitGuildOffice() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("GUILD OFFICE");
        System.out.println("════════════════════════════════════");
        liaNPC.talk();
        liaNPC.startInteraction(player);
    }

    private void visitKingdomInn() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("KINGDOM INN");
        System.out.println("════════════════════════════════════");
        righeardINN.talk();
        righeardINN.startInteraction(player);
    }

    private void visitVillageInn() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("VILLAGE INN");
        System.out.println("════════════════════════════════════");
        hanaINN.talk();
        hanaINN.startInteraction(player);
    }

    private void visitGuildBar() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("GUILD BAR");
        System.out.println("════════════════════════════════════");
        System.out.println("A lively tavern filled with adventurers.");
        System.out.println("It's a place where information is shared among adventurers.");
        System.out.println("(Services coming soon...)");
    }

    private void visitCathedral() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("CATHEDRAL");
        System.out.println("════════════════════════════════════");
        System.out.println("A majestic cathedral stands before you.");
        System.out.println("You feel a sense of peace here.");
        System.out.println("(No services available at this time)");
    }

    private void visitCastle() {
        System.out.println("\n════════════════════════════════════");
        System.out.println("CASTLE ENTRANCE");
        System.out.println("════════════════════════════════════");
        
        if (player.getAdventureRank().isAtLeastRank(AdventureRank.C)) {
            System.out.println("Welcome, " + player.getAdventureRank().getDisplayName() + " adventurer!");
            System.out.println("You are permitted to enter the castle.");
            System.out.println("(Castle interior coming soon)");
        } else {
            System.out.println("Guard: Stop! You need at least C-Rank status to enter.");
            System.out.println("Your current rank: " + player.getAdventureRank().getDisplayName());
            System.out.println("Please visit the Guild Office to register or advance your rank.");
        }
    }

    private void viewInventory() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║          YOUR INVENTORY            ║");
        System.out.println("╠════════════════════════════════════╣");

        if (player.getInventory().isEmpty()) {
            System.out.println("║ Your inventory is empty!           ║");
        } else {
            for (int i = 0; i < player.getInventory().size(); i++) {
                Item item = player.getInventory().get(i);
                String itemInfo = (i + 1) + ". " + item.getDisplayName();
                System.out.printf("║ %-32s║\n", itemInfo);
            }
        }
        System.out.println("╚════════════════════════════════════╝");
    }

    private void sleep() {
        if (!player.hasActiveInnRoom()) {
            System.out.println("\nYou cannot sleep here! You need to rent a room at an INN first.");
            System.out.println("Find an INN at the Village or Kingdom.");
            return;
        }

        InnRoom room = player.getCurrentInnRoom();
        System.out.println("\nYou enter your cozy INN room...");
        System.out.println("Available sleep time: " + room.getRemainingHours() + " hours");
        
        System.out.print("How many hours do you want to sleep? (1-" + room.getRemainingHours() + "): ");
        int sleepHours = 0;
        try {
            sleepHours = scanner.nextInt();
            scanner.nextLine();
        } catch (Exception e) {
            System.out.println("Error reading input!");
            try {
                scanner.nextLine();
            } catch (Exception ex) {}
            return;
        }

        if (sleepHours < 1 || sleepHours > room.getRemainingHours()) {
            System.out.println("Invalid sleep duration!");
            return;
        }

        // Advance time
        for (int i = 0; i < sleepHours * 2; i++) {
            timeSystem.incrementAction();
        }

        // Heal and restore energy
        player.heal(player.getMaxHealth() / 2);
        player.restoreEnergy(player.getMaxEnergy());

        // Deduct hours from room
        room.useHours(sleepHours);
        
        if (room.isExpired()) {
            System.out.println("\nYou wake up well-rested!");
            System.out.println("Your INN room key has expired.");
            player.expireInnRoom();
            player.removeItemFromInventory(player.getInventory().indexOf(room));
        } else {
            System.out.println("\nYou wake up refreshed!");
            System.out.println("Your room still has " + room.getRemainingHours() + " hours remaining.");
        }
    }

    private void quitGame() {
        System.out.println("\n╔═════════════════════════════════════════╗");
        System.out.println("║      Thanks for playing!               ║");
        System.out.println("╚═════════════════════════════════════════╝");
        gameRunning = false;
    }
}
