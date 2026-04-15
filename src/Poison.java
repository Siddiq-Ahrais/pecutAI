public class Poison extends Item {
    private int damageAmount;

    public Poison(int damageAmount) {
        super("Poison", "Inflicts " + damageAmount + " damage to opponent", ItemType.CONSUMABLE);
        this.damageAmount = damageAmount;
    }

    @Override
    public void use(Character user, Character target) {
        target.applyPoison(damageAmount);
        System.out.println(user.getName() + " poisoned " + target.getName() + 
                         " for " + damageAmount + " damage!");
    }
}
