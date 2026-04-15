public class Character {
    private String name;
    private int maxHealth;
    private int currentHealth;
    private int baseAttackPower;
    private int attackBoostAmount;
    private int attackBoostDuration;
    private Status status;

    public Character(String name, int maxHealth, int attackPower) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.baseAttackPower = attackPower;
        this.attackBoostAmount = 0;
        this.attackBoostDuration = 0;
        this.status = new Status();
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return currentHealth;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getAttackPower() {
        int totalAttack = baseAttackPower + (status.getStrength() / 10) + attackBoostAmount;
        return Math.max(1, totalAttack);
    }

    public Status getStatus() {
        return status;
    }

    public boolean isAlive() {
        return currentHealth > 0;
    }

    public void takeDamage(int damage) {
        currentHealth -= damage;
        if (currentHealth < 0) {
            currentHealth = 0;
        }
    }

    public void heal(int amount) {
        currentHealth += amount;
        if (currentHealth > maxHealth) {
            currentHealth = maxHealth;
        }
    }

    public void applyAttackBoost(int boostAmount, int duration) {
        this.attackBoostAmount = boostAmount;
        this.attackBoostDuration = duration;
    }

    public void applyPoison(int damagePerTurn) {
        takeDamage(damagePerTurn);
    }

    public void endTurn() {
        // Decrease attack boost duration
        if (attackBoostDuration > 0) {
            attackBoostDuration--;
            if (attackBoostDuration == 0) {
                attackBoostAmount = 0;
            }
        }
    }

    public String getStatusString() {
        String status = String.format("%s - Health: %d/%d, Attack: %d", 
            name, currentHealth, maxHealth, getAttackPower());
        if (attackBoostDuration > 0) {
            status += String.format(" (Boosted for %d turn(s))", attackBoostDuration);
        }
        return status;
    }
}
