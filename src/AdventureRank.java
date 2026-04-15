public enum AdventureRank {
    UNRANKED("Unranked", 0),
    F("F-Rank", 1),
    E("E-Rank", 2),
    D("D-Rank", 3),
    C("C-Rank", 4),
    B("B-Rank", 5),
    A("A-Rank", 6),
    S("S-Rank", 7);

    private String displayName;
    private int level;

    AdventureRank(String displayName, int level) {
        this.displayName = displayName;
        this.level = level;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getLevel() {
        return level;
    }

    public boolean isAtLeastRank(AdventureRank other) {
        return this.level >= other.level;
    }
}
