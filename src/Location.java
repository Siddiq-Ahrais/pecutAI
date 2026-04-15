public enum Location {
    SLUMS("Slums", "A dangerous area filled with poor and desperate people"),
    CROSSROAD("Crossroad", "A junction connecting different regions"),
    VILLAGE("Village", "A peaceful rural settlement"),
    KINGDOM("Kingdom", "The capital city of the realm"),
    CATHEDRAL("Cathedral", "A grand religious monument"),
    CASTLE("Castle", "The royal castle, home of the nobility"),
    LAKE("Lake", "A fresh water body surrounded by nature"),
    OCEAN("Ocean", "The vast open sea"),
    BEACH("Beach", "Sandy shores meeting the ocean"),
    ISLAND("Island", "An isolated landmass in the sea");

    private String name;
    private String description;

    Location(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}
