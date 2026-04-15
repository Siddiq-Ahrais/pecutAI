import java.util.Scanner;

public class GuildNPC extends NPC {
    private Scanner scanner;

    public GuildNPC(String name, String title, Location location, Scanner scanner) {
        super(name, title, location);
        this.scanner = scanner;
    }

    @Override
    public void talk() {
        System.out.println("\n" + name + ": Welcome to the Guild Office, adventurer!");
        System.out.println("I'm " + name + ", the " + title + ".");
        System.out.println("What brings you here today?");
    }

    public void startInteraction(Player player) {
        while (true) {
            System.out.println("\n════════════════════════════════════");
            System.out.println("1. Talk");
            System.out.println("2. Register as an Adventurer");
            System.out.println("3. Leave");
            System.out.println("════════════════════════════════════");
            
            System.out.print("Choose action (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    handleTalk(player);
                    break;
                case 2:
                    handleRegistration(player);
                    break;
                case 3:
                    System.out.println(name + ": Farewell, adventurer!");
                    return;
                default:
                    System.out.println("Invalid action!");
            }
        }
    }

    private void handleTalk(Player player) {
        System.out.println("\n" + name + ": So, you're an adventurer, eh?");
        System.out.println("We rank adventurers from F-Rank (weakest) to S-Rank (strongest).");
        System.out.println("Your current rank: " + player.getAdventureRank().getDisplayName());
        
        if (!player.isGuildMember()) {
            System.out.println("You're not registered with the guild yet.");
            System.out.println("Would you like to register?");
        } else {
            System.out.println("You're doing well so far!");
        }
    }

    private void handleRegistration(Player player) {
        if (player.isGuildMember()) {
            System.out.println("\n" + name + ": You're already registered with us!");
            System.out.println("Your current rank is: " + player.getAdventureRank().getDisplayName());
            return;
        }

        System.out.println("\n" + name + ": Registering as an adventurer, are you?");
        System.out.println("Let me get your information...");
        System.out.println("You will start as F-Rank. Progress through the ranks by completing challenges!");
        System.out.println("\n" + name + ": Welcome to the guild, adventurer!");
        
        player.registerAsGuildMember();
        System.out.println("You are now registered as a Guild Member with F-Rank!");
    }
}
