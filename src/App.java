public class App {
    public static void main(String[] args) throws Exception {
        // Create player character
        Player player = new Player("Hero", 100, 15, 100);

        // Add starting items to player inventory
        player.addItemToInventory(new HealthPotion(30));
        player.addItemToInventory(new HealthPotion(30));
        player.addItemToInventory(new AttackBoost(10, 2));
        player.addItemToInventory(new Poison(20));

        // Create and start the game engine
        GameEngine game = new GameEngine(player);
        game.start();
    }
}
