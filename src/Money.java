public class Money {
    public static final int COPPER_TO_SILVER = 100;
    public static final int SILVER_TO_GOLD = 100;
    public static final int GOLD_TO_PLATINUM = 1000;

    private long platinum;
    private long gold;
    private long silver;
    private long copper;

    public Money() {
        this.platinum = 0;
        this.gold = 0;
        this.silver = 0;
        this.copper = 0;
    }

    public Money(long copper) {
        this();
        addCopper(copper);
    }

    public void addCopper(long amount) {
        copper += amount;
        normalize();
    }

    public void addSilver(long amount) {
        silver += amount;
        normalize();
    }

    public void addGold(long amount) {
        gold += amount;
        normalize();
    }

    public void addPlatinum(long amount) {
        platinum += amount;
        normalize();
    }

    private void normalize() {
        silver += copper / COPPER_TO_SILVER;
        copper %= COPPER_TO_SILVER;

        gold += silver / SILVER_TO_GOLD;
        silver %= SILVER_TO_GOLD;

        platinum += gold / GOLD_TO_PLATINUM;
        gold %= GOLD_TO_PLATINUM;
    }

    public boolean canAfford(Money cost) {
        long totalCopper = getTotalAsCopper();
        long costTotal = cost.getTotalAsCopper();
        return totalCopper >= costTotal;
    }

    public void spend(Money amount) {
        if (canAfford(amount)) {
            long total = getTotalAsCopper();
            total -= amount.getTotalAsCopper();
            this.platinum = 0;
            this.gold = 0;
            this.silver = 0;
            this.copper = total;
            normalize();
        }
    }

    public long getTotalAsCopper() {
        return copper + (silver * COPPER_TO_SILVER) + 
               (gold * COPPER_TO_SILVER * SILVER_TO_GOLD) + 
               (platinum * COPPER_TO_SILVER * SILVER_TO_GOLD * GOLD_TO_PLATINUM);
    }

    public String getFormattedString() {
        if (platinum > 0) {
            return String.format("%dP %dG %dS %dC", platinum, gold, silver, copper);
        } else if (gold > 0) {
            return String.format("%dG %dS %dC", gold, silver, copper);
        } else if (silver > 0) {
            return String.format("%dS %dC", silver, copper);
        } else {
            return String.format("%dC", copper);
        }
    }

    public Money copy() {
        Money m = new Money();
        m.platinum = this.platinum;
        m.gold = this.gold;
        m.silver = this.silver;
        m.copper = this.copper;
        return m;
    }
}
