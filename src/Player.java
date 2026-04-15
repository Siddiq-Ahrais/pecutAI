import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Player extends Character {
    private Location currentLocation;
    private int maxEnergy;
    private int currentEnergy;
    private List<Item> inventory;
    private Money money;
    private AdventureRank adventureRank;
    private boolean isGuildMember;
    private Map<String, Integer> monsterKills;  // Track monsters killed
    private InnRoom currentInnRoom;  // Current INN room key being used

    public Player(String name, int maxHealth, int attackPower, int maxEnergy) {
        super(name, maxHealth, attackPower);
        this.currentLocation = Location.SLUMS;
        this.maxEnergy = maxEnergy;
        this.currentEnergy = maxEnergy;
        this.inventory = new ArrayList<>();
        this.money = new Money(500); // Start with 500 copper
        this.adventureRank = AdventureRank.UNRANKED;
        this.isGuildMember = false;
        this.monsterKills = new HashMap<>();
        this.currentInnRoom = null;
    }

    public Location getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(Location location) {
        this.currentLocation = location;
    }

    public int getEnergy() {
        return currentEnergy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void useEnergy(int amount) {
        currentEnergy -= amount;
        if (currentEnergy < 0) {
            currentEnergy = 0;
        }
    }

    public void restoreEnergy(int amount) {
        currentEnergy += amount;
        if (currentEnergy > maxEnergy) {
            currentEnergy = maxEnergy;
        }
    }

    public void addItemToInventory(Item item) {
        inventory.add(item);
    }

    public List<Item> getInventory() {
        return inventory;
    }

    public Item removeItemFromInventory(int index) {
        if (index >= 0 && index < inventory.size()) {
            return inventory.remove(index);
        }
        return null;
    }

    public String getDashboard(TimeSystem timeSystem) {
        StringBuilder dashboard = new StringBuilder();
        Status playerStats = super.getStatus();
        dashboard.append("╔═══════════════════════════════════════╗\n");
        dashboard.append("║        ADVENTURE DASHBOARD            ║\n");
        dashboard.append("╠═══════════════════════════════════════╣\n");
        dashboard.append(String.format("║ Time: %-31s║\n", timeSystem.getFullTimeStatus()));
        dashboard.append(String.format("║ Location: %-26s║\n", currentLocation.getName()));
        dashboard.append(String.format("║ Rank: %-31s║\n", adventureRank.getDisplayName()));
        dashboard.append(String.format("║ HP: %d/%d | Energy: %d/%d%s║\n", 
            getHealth(), getMaxHealth(), currentEnergy, maxEnergy, padRight("", 5)));
        dashboard.append(String.format("║ %s║\n", padRight(playerStats.getStatusString(), 35)));
        dashboard.append(String.format("║ Money: %-30s║\n", money.getFormattedString()));
        dashboard.append("╚═══════════════════════════════════════╝");
        return dashboard.toString();
    }

    public Money getMoney() {
        return money;
    }

    public void addMoney(Money amount) {
        money.addCopper(amount.getTotalAsCopper());
    }

    public boolean spendMoney(Money amount) {
        if (money.canAfford(amount)) {
            money.spend(amount);
            return true;
        }
        return false;
    }

    public AdventureRank getAdventureRank() {
        return adventureRank;
    }

    public void setAdventureRank(AdventureRank rank) {
        this.adventureRank = rank;
    }

    public boolean isGuildMember() {
        return isGuildMember;
    }

    public void registerAsGuildMember() {
        this.isGuildMember = true;
        if (adventureRank == AdventureRank.UNRANKED) {
            this.adventureRank = AdventureRank.F;
        }
    }

    public void recordMonsterKill(String monsterType) {
        monsterKills.put(monsterType, monsterKills.getOrDefault(monsterType, 0) + 1);
    }

    public int getMonsterKillCount(String monsterType) {
        return monsterKills.getOrDefault(monsterType, 0);
    }

    public int getTotalMonsterKills() {
        return monsterKills.values().stream().mapToInt(Integer::intValue).sum();
    }

    public void setCurrentInnRoom(InnRoom room) {
        this.currentInnRoom = room;
    }

    public InnRoom getCurrentInnRoom() {
        return currentInnRoom;
    }

    public boolean hasActiveInnRoom() {
        return currentInnRoom != null && currentInnRoom.isActiveKey();
    }

    public void expireInnRoom() {
        if (currentInnRoom != null) {
            currentInnRoom.useHours(currentInnRoom.getRemainingHours());
            currentInnRoom = null;
        }
    }

    private String padRight(String str, int length) {
        while (str.length() < length) {
            str += " ";
        }
        return str;
    }
}
