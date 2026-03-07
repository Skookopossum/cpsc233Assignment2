package rw.enums;

/**
 * Enumeration of movement speeds
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public enum MovementSpeed {
    //2 types, fast or slow
    FAST(2), NORMAL(1);

    /**
     * Each movement type has a speed (Manhattan cell distance)
     */
    private final int speed;

    /**
     * Movement types are constructed with a Manhattan distance indicator
     *
     * @param speed The Manhattan distance of the speed
     */
    MovementSpeed(int speed) {
        this.speed = speed;
    }

    /**
     * Helper to look up a matching movement speed  based on a single character that is first letter of name
     *
     * @param type The char that is the first letter of movement speed(upper case)
     * @return The enum type of the speed
     */
    public static MovementSpeed getMovementSpeed(char type) {
        if (type == 'F') {
            return FAST;
        } else if (type == 'N') {
            return NORMAL;
        } else {
            throw new IllegalArgumentException("Movement speed " + type + " is not valid (F)ast/(N)ormal)!");
        }
    }

    /**
     * Get the Manhattan distance of the movement
     *
     * @return The Manhattan distance of the speed
     */
    public int getMovementSpeed() {
        return speed;
    }
}
