public class NPC {
    protected String name;
    protected String title;
    protected Location location;

    public NPC(String name, String title, Location location) {
        this.name = name;
        this.title = title;
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public Location getLocation() {
        return location;
    }

    public void talk() {
        System.out.println(name + ": Hello, adventurer!");
    }
}
