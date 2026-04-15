public class AttackBoost extends Item {
    private int boostAmount;
    private int duration;

    public AttackBoost(int boostAmount, int duration) {
        super("Attack Boost", "Increases attack by " + boostAmount + " for " + duration + " turn(s)", ItemType.CONSUMABLE);
        this.boostAmount = boostAmount;
        this.duration = duration;
    }

    @Override
    public void use(Character user, Character target) {
        user.applyAttackBoost(boostAmount, duration);
        System.out.println(user.getName() + " used " + name + " and gained +" + 
                         boostAmount + " attack for " + duration + " turn(s)!");
    }
}
