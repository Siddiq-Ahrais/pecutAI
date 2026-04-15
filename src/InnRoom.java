public class InnRoom extends Item {
    private int maxSleepHours;
    private int remainingHours;
    private boolean isUsed;

    public InnRoom(int sleepHours) {
        super("Inn Room Key", "A key to a room at the local inn (good for " + sleepHours + " hours)", ItemType.KEY_ITEM);
        this.maxSleepHours = sleepHours;
        this.remainingHours = sleepHours;
        this.isUsed = false;
    }

    public int getRemainingHours() {
        return remainingHours;
    }

    public void useHours(int hours) {
        remainingHours -= hours;
        if (remainingHours <= 0) {
            isUsed = true;
            remainingHours = 0;
        }
    }

    public boolean isExpired() {
        return remainingHours <= 0;
    }

    public boolean isActiveKey() {
        return !isUsed && remainingHours > 0;
    }

    @Override
    public void use(Character user, Character target) {
        // INN keys are used through the INN interaction system, not this method
        System.out.println("Use the INN interface to utilize this room key.");
    }
}
