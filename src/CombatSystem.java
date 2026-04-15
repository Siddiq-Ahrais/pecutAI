import java.util.List;
import java.util.Scanner;

public class CombatSystem {
    private Player player;
    private Character enemy;
    private int turnCount;
    private Scanner scanner;

    public CombatSystem(Player player, Character enemy, Scanner scanner) {
        this.player = player;
        this.enemy = enemy;
        this.turnCount = 0;
        this.scanner = scanner;
    }

    public void displayStatus() {
        System.out.println("\n========== BATTLE STATUS ==========");
        System.out.println(player.getStatusString());
        System.out.println(enemy.getStatusString());
        System.out.println("===================================");
    }

    public void displayPlayerActions() {
        System.out.println("\n--- " + player.getName() + "'s Turn ---");
        System.out.println("1. Attack");
        System.out.println("2. Use Item");
        System.out.println("3. Defend");
        
        List<Item> inventory = player.getInventory();
        if (!inventory.isEmpty()) {
            System.out.println("\nInventory:");
            for (int i = 0; i < inventory.size(); i++) {
                Item item = inventory.get(i);
                System.out.println("  " + (i + 1) + ". " + item.getDisplayName() + 
                                 " - " + item.getDescription());
            }
        }
    }

    public void playerAttack() {
        int damage = player.getAttackPower();
        enemy.takeDamage(damage);
        System.out.println(player.getName() + " attacks " + enemy.getName() + 
                         " for " + damage + " damage!");
    }

    public void enemyAttack() {
        int damage = enemy.getAttackPower();
        player.takeDamage(damage);
        System.out.println(enemy.getName() + " attacks " + player.getName() + 
                         " for " + damage + " damage!");
    }

    public void startBattle() {
        System.out.println("\n========== BATTLE START! ==========");
        System.out.println(player.getName() + " vs " + enemy.getName());
        System.out.println("===================================\n");

        while (player.isAlive() && enemy.isAlive()) {
            turnCount++;
            System.out.println("\n--- TURN " + turnCount + " ---");
            displayStatus();
            displayPlayerActions();

            System.out.print("\nChoose action (1-3): ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    playerAttack();
                    break;
                case 2:
                    List<Item> inventory = player.getInventory();
                    if (inventory.isEmpty()) {
                        System.out.println("No items in inventory!");
                        continue;
                    }
                    System.out.print("Choose item (1-" + inventory.size() + "): ");
                    int itemChoice = scanner.nextInt() - 1;
                    if (itemChoice >= 0 && itemChoice < inventory.size()) {
                        Item item = inventory.get(itemChoice);
                        item.use(player, enemy);
                        inventory.remove(itemChoice);
                    } else {
                        System.out.println("Invalid item!");
                        continue;
                    }
                    break;
                case 3:
                    System.out.println(player.getName() + " defended!");
                    break;
                default:
                    System.out.println("Invalid action!");
                    continue;
            }

            if (!enemy.isAlive()) {
                break;
            }

            // Enemy turn
            System.out.println("\n--- " + enemy.getName() + "'s Turn ---");
            int randomAction = (int) (Math.random() * 3);
            
            switch (randomAction) {
                case 0:
                    enemyAttack();
                    break;
                case 1:
                    System.out.println(enemy.getName() + " defended!");
                    break;
                default:
                    System.out.println(enemy.getName() + " is preparing...");
            }

            // End turn effects
            player.endTurn();
            enemy.endTurn();

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        endBattle();
    }

    private void endBattle() {
        System.out.println("\n========== BATTLE END! ==========");
        if (player.isAlive()) {
            System.out.println(player.getName() + " WINS!");
        } else {
            System.out.println(enemy.getName() + " WINS!");
        }
        System.out.println("=================================");
    }
}
