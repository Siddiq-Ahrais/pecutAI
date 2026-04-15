public class Enemy extends Character {
    public enum EnemyType {
        RAT("Rat", 15, 5),
        BAT("Bat", 12, 6),
        SNAKE("Snake", 20, 8);

        private String name;
        private int health;
        private int attack;

        EnemyType(String name, int health, int attack) {
            this.name = name;
            this.health = health;
            this.attack = attack;
        }

        public String getName() {
            return name;
        }

        public int getHealth() {
            return health;
        }

        public int getAttack() {
            return attack;
        }
    }

    private EnemyType type;

    public Enemy(EnemyType type) {
        super(type.getName(), type.getHealth(), type.getAttack());
        this.type = type;
    }

    public EnemyType getType() {
        return type;
    }

    public Item getDrop() {
        switch (type) {
            case RAT:
                return new MonsterDrop("Rat Tail", "Tail of a rat, can be used as evidence", Item.ItemType.KEY_ITEM);
            case BAT:
                return new MonsterDrop("Bat Ear", "Ear of a bat, can be used as evidence", Item.ItemType.KEY_ITEM);
            case SNAKE:
                return new MonsterDrop("Snake Scale", "Scale of a snake, can be used as evidence", Item.ItemType.KEY_ITEM);
            default:
                return null;
        }
    }
}
