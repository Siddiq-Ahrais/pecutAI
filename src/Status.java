public class Status {
    private int strength;     // STR: increases damage
    private int intelligence; // INT: enables Speech skill, cheaper prices
    private int dexterity;    // DEX: enables Handyman skill
    private int agility;      // AGI: dodge/speed

    public Status() {
        this.strength = 10;
        this.intelligence = 10;
        this.dexterity = 10;
        this.agility = 10;
    }

    public Status(int str, int intel, int dex, int agi) {
        this.strength = str;
        this.intelligence = intel;
        this.dexterity = dex;
        this.agility = agi;
    }

    public int getStrength() {
        return strength;
    }

    public int getIntelligence() {
        return intelligence;
    }

    public int getDexterity() {
        return dexterity;
    }

    public int getAgility() {
        return agility;
    }

    public void addStrength(int amount) {
        this.strength += amount;
    }

    public void addIntelligence(int amount) {
        this.intelligence += amount;
    }

    public void addDexterity(int amount) {
        this.dexterity += amount;
    }

    public void addAgility(int amount) {
        this.agility += amount;
    }

    public String getStatusString() {
        return String.format("STR: %d | INT: %d | DEX: %d | AGI: %d", 
            strength, intelligence, dexterity, agility);
    }
}
