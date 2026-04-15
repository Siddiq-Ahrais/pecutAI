import java.util.Random;

public class World {
    private Random random;

    public World() {
        this.random = new Random();
    }

    public void displayLocationInfo(Location location) {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║ " + padCenter(location.getName(), 32) + " ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ " + padCenter(location.getDescription(), 32) + " ║");
        System.out.println("╚════════════════════════════════════╝");
    }

    public Location[] getAvailableLocations() {
        return Location.values();
    }

    public Character spawnEnemy(Location location, TimeSystem timeSystem) {
        if (location == Location.SLUMS) {
            int enemyType = random.nextInt(3);
            switch (enemyType) {
                case 0:
                    return new Enemy(Enemy.EnemyType.RAT);
                case 1:
                    return new Enemy(Enemy.EnemyType.SNAKE);
                case 2:
                    return new Enemy(Enemy.EnemyType.BAT);
            }
        }
        // More locations can have enemies added here in the future
        return null;
    }

    public Item getMonsterDrop(String monsterType) {
        switch (monsterType.toLowerCase()) {
            case "rat":
                return new MonsterDrop("Rat Tail", "Tail of a rat, can be used as evidence", Item.ItemType.KEY_ITEM);
            case "bat":
                return new MonsterDrop("Bat Ear", "Ear of a bat, can be used as evidence", Item.ItemType.KEY_ITEM);
            case "snake":
                return new MonsterDrop("Snake Scale", "Scale of a snake, can be used as evidence", Item.ItemType.KEY_ITEM);
            default:
                return null;
        }
    }

    public void displayMap() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║          WORLD MAP                 ║");
        System.out.println("╠════════════════════════════════════╣");
        Location[] locations = getAvailableLocations();
        for (int i = 0; i < locations.length; i++) {
            System.out.printf("║ %d. %-30s ║\n", (i + 1), locations[i].getName());
        }
        System.out.println("╚════════════════════════════════════╝");
    }

    private String padCenter(String str, int width) {
        int totalPad = width - str.length();
        int leftPad = totalPad / 2;
        int rightPad = totalPad - leftPad;
        return " ".repeat(leftPad) + str + " ".repeat(rightPad);
    }
}
