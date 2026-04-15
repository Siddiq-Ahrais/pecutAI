public abstract class Item {
    public enum ItemType {
        CONSUMABLE("Consumable"),
        WEAPON("Weapon"),
        ACCESSORY("Accessory"),
        KEY_ITEM("Key Item");

        private String displayName;

        ItemType(String displayName) {
            this.displayName = displayName;
        }

        public String getDisplayName() {
            return displayName;
        }
    }

    protected String name;
    protected String description;
    protected ItemType type;

    public Item(String name, String description, ItemType type) {
        this.name = name;
        this.description = description;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ItemType getType() {
        return type;
    }

    public String getDisplayName() {
        return (name != null && !name.isEmpty()) ? name : type.getDisplayName();
    }

    public abstract void use(Character user, Character target);
}

