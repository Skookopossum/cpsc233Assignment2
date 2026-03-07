package rw.enums;

import rw.Main;

/**
 * Enumeration of directions in 2D grid
 * Helper class contains index adjustments if movement is wanted in that direction
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public enum Direction {
    NORTH(-1, 0),
    EAST(0, 1),
    SOUTH(1, 0),
    WEST(0, -1),
    STAY(0, 0);
    /**
     * Row adjustment to move that direction
     */
    private final int rowChange;
    /**
     * Column adjustment to move that direction
     */
    private final int columnChange;

    /**
     * Each direction has a row/col adjustment
     *
     * @param rowChange    The change of row that would indicate going this direction
     * @param columnChange The change of column that would indicate going this direction
     */
    Direction(int rowChange, int columnChange) {
        this.rowChange = rowChange;
        this.columnChange = columnChange;
    }

    /**
     * Get a random direction from the set of 4 available options that aren't STAY
     *
     * @return A random Direction from the available 4 directions that aren't STAY
     */
    public static Direction getRandomDirection() {
        return Direction.values()[Main.random.nextInt(Direction.values().length - 1)];
    }

    /**
     * Get list of directions that matches an i,j adjustment to current location
     *
     * @param rowChange    The rowChange change
     * @param columnChange The column change
     * @return A direction array that matches the requested rowChange/col change
     */
    public static Direction[] getDirections(int rowChange, int columnChange) {
        if (rowChange < 0 && columnChange < 0) {
            return new Direction[]{Direction.WEST, Direction.NORTH};
        } else if (rowChange < 0 && columnChange == 0) {
            return new Direction[]{Direction.NORTH, Direction.WEST, Direction.EAST};
        } else if (rowChange < 0 && columnChange > 0) {
            return new Direction[]{Direction.NORTH, Direction.EAST};
        } else if (rowChange == 0 && columnChange < 0) {
            return new Direction[]{Direction.WEST, Direction.SOUTH, Direction.NORTH};
        } else if (rowChange == 0 && columnChange == 0) {
            return new Direction[]{Direction.STAY};
        } else if (rowChange == 0 && columnChange > 0) {
            return new Direction[]{Direction.EAST, Direction.NORTH, Direction.SOUTH};
        } else if (rowChange > 0 && columnChange < 0) {
            return new Direction[]{Direction.SOUTH, Direction.WEST};
        } else if (rowChange > 0 && columnChange == 0) {
            return new Direction[]{Direction.SOUTH, Direction.EAST, Direction.WEST};
        } else {
            return new Direction[]{Direction.EAST, Direction.SOUTH};
        }
    }

    /**
     * Access row adjustment required to move that direction
     *
     * @return The row adjustment to move that direction
     */
    public int getRowChange() {
        return rowChange;
    }

    /**
     * Access column adjustment required to move that direction
     *
     * @return The column adjustment to move that direction
     */
    public int getColumnChange() {
        return columnChange;
    }
}
