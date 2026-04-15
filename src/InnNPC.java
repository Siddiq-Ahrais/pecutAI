import java.util.Scanner;

public class InnNPC extends NPC {
    private int roomPriceCopper;
    private Scanner scanner;

    public InnNPC(String name, String title, Location location, int roomPrice, Scanner scanner) {
        super(name, title, location);
        this.roomPriceCopper = roomPrice;
        this.scanner = scanner;
    }

    @Override
    public void talk() {
        System.out.println("\n" + name + ": Welcome to our inn!");
        System.out.println("I'm " + name + ", the " + title + ".");
        System.out.println("Would you like to rest here?");
    }

    public void startInteraction(Player player) {
        while (true) {
            System.out.println("\n════════════════════════════════════");
            System.out.println("1. Buy a Room (Rest)");
            System.out.println("2. Talk");
            System.out.println("3. Leave");
            System.out.println("════════════════════════════════════");
            
            System.out.print("Choose action (1-3): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    handleBuyRoom(player);
                    break;
                case 2:
                    handleTalk();
                    break;
                case 3:
                    System.out.println(name + ": Thank you for visiting!");
                    return;
                default:
                    System.out.println("Invalid action!");
            }
        }
    }

    private void handleBuyRoom(Player player) {
        Money price = new Money(roomPriceCopper);
        
        if (!player.getMoney().canAfford(price)) {
            System.out.println(name + ": I'm sorry, but you don't have enough money.");
            System.out.println("Room costs: " + price.getFormattedString());
            System.out.println("Your money: " + player.getMoney().getFormattedString());
            return;
        }

        System.out.println(name + ": Great! How many hours would you like to stay?");
        System.out.print("Choose (1-12 hours): ");
        int hours = scanner.nextInt();
        scanner.nextLine();

        if (hours < 1 || hours > 12) {
            System.out.println(name + ": That's not a valid option.");
            return;
        }

        player.spendMoney(price);
        InnRoom room = new InnRoom(hours);
        player.addItemToInventory(room);
        player.setCurrentInnRoom(room);

        System.out.println(name + ": Wonderful! Here's your room key.");
        System.out.println("You can now sleep in your room for " + hours + " hours.");
    }

    private void handleTalk() {
        System.out.println("\n" + name + ": This is a cozy inn for adventurers.");
        System.out.println("Feel free to rest here whenever you need to recover.");
        System.out.println("The beds are comfortable, and we serve good meals!");
    }
}
