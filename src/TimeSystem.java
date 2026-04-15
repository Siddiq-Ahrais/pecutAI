public class TimeSystem {
    private int currentTime; // 0-23, representing hours (0 = midnight, 12 = noon)
    private int actionCount; // Counter for player actions
    private static final int ACTIONS_PER_HOUR = 2; // Every 2 actions = 1 hour

    public TimeSystem() {
        this.currentTime = 0; // Start at midnight
        this.actionCount = 0;
    }

    public void incrementAction() {
        actionCount++;
        if (actionCount >= ACTIONS_PER_HOUR) {
            actionCount = 0;
            incrementHour();
        }
    }

    private void incrementHour() {
        currentTime = (currentTime + 1) % 24;
    }

    public int getCurrentTime() {
        return currentTime;
    }

    public String getTimeString() {
        return String.format("%02d:00", currentTime);
    }

    public String getTimeOfDay() {
        if (currentTime >= 6 && currentTime < 12) {
            return "Morning";
        } else if (currentTime >= 12 && currentTime < 18) {
            return "Afternoon";
        } else if (currentTime >= 18 && currentTime < 21) {
            return "Evening";
        } else {
            return "Night";
        }
    }

    public String getFullTimeStatus() {
        return getTimeString() + " (" + getTimeOfDay() + ")";
    }
}
