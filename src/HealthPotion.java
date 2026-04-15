public class HealthPotion extends Item {
    private int healAmount;

    public HealthPotion(int healAmount) {
        super("Health Potion", "Restores " + healAmount + " HP", ItemType.CONSUMABLE);
        this.healAmount = healAmount;
    }

    @Override
    public void use(Character user, Character target) {
        user.heal(healAmount);
        System.out.println(user.getName() + " used " + name + " and recovered " + 
                         Math.min(healAmount, user.getMaxHealth() - user.getHealth() + healAmount) + " HP!");
    }
}
