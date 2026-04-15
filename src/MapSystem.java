import java.util.*;

public class MapSystem {
    private static final Map<Location, List<Location>> connections = new HashMap<>();
    private static final Map<Location, String> checkpoints = new HashMap<>();

    static {
        // Initialize map connections
        connections.put(Location.SLUMS, Arrays.asList(Location.KINGDOM, Location.CROSSROAD));
        connections.put(Location.CROSSROAD, Arrays.asList(Location.SLUMS, Location.VILLAGE, Location.LAKE));
        connections.put(Location.VILLAGE, Arrays.asList(Location.CROSSROAD, Location.BEACH, Location.OCEAN));
        connections.put(Location.BEACH, Arrays.asList(Location.VILLAGE));
        connections.put(Location.OCEAN, Arrays.asList(Location.VILLAGE, Location.ISLAND));
        connections.put(Location.LAKE, Arrays.asList(Location.CROSSROAD));
        connections.put(Location.ISLAND, Arrays.asList(Location.OCEAN));
        connections.put(Location.KINGDOM, Arrays.asList(Location.SLUMS, Location.CROSSROAD, Location.CATHEDRAL, Location.CASTLE));
        connections.put(Location.CATHEDRAL, Arrays.asList(Location.KINGDOM));
        connections.put(Location.CASTLE, Arrays.asList(Location.KINGDOM));

        // Initialize checkpoint names
        checkpoints.put(Location.SLUMS, "Slums Checkpoint");
        checkpoints.put(Location.CROSSROAD, "Crossroad Checkpoint");
        checkpoints.put(Location.VILLAGE, "Village Checkpoint");
        checkpoints.put(Location.BEACH, "Beach Checkpoint");
        checkpoints.put(Location.OCEAN, "Ocean Checkpoint");
        checkpoints.put(Location.LAKE, "Lake Checkpoint");
        checkpoints.put(Location.ISLAND, "Island Checkpoint");
        checkpoints.put(Location.KINGDOM, "Kingdom Checkpoint");
        checkpoints.put(Location.CATHEDRAL, "Cathedral Checkpoint");
        checkpoints.put(Location.CASTLE, "Castle Checkpoint");
    }

    public static List<Location> getConnectedLocations(Location from) {
        return connections.getOrDefault(from, new ArrayList<>());
    }

    public static boolean canTravelTo(Location from, Location to) {
        List<Location> connected = getConnectedLocations(from);
        return connected.contains(to);
    }

    public static String getCheckpointName(Location location) {
        return checkpoints.getOrDefault(location, "Unknown Checkpoint");
    }

    public static Location[] getTeleportLocations() {
        // All locations except Island and Slums can be reached via teleporter
        return new Location[]{Location.CROSSROAD, Location.KINGDOM, Location.VILLAGE, 
                           Location.BEACH, Location.OCEAN, Location.LAKE, Location.CATHEDRAL, Location.CASTLE};
    }
}
