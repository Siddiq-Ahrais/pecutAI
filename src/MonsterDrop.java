public class MonsterDrop extends Item {
    public MonsterDrop(String name, String description, ItemType type) {
        super(name, description, type);
    }

    @Override
    public void use(Character user, Character target) {
        System.out.println("This item is used for trading or evidence submission.");
    }
}
