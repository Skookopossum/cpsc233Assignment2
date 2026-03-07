package rw.battle;

import rw.enums.Symbol;
import rw.interfaces.Drawable;
import rw.interfaces.Entity;

/**
 * A singleton class for Walls (As we only ever need one)
 * Currently only used to indicate parts of battle that Robots can not move to or attack
 * in the local view of the Battle given to robots
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public final class Wall implements Drawable, Entity {
    /**
     * We only need one wall, so we'll re-use this one (a singleton) over and over
     */
    private static final Wall wall = new Wall();

    /**
     * We will hide constructor so that Walls can never get made and only the single wall is accessible and re-usable through getWall()
     */
    private Wall() {
    }

    /**
     * If we want a wall we'll use the get Wall to re-use the same wall over and over
     *
     * @return The one single Wall that will ever exist can be accessed this way
     */
    public static Wall getWall() {
        return wall;
    }

    /**
     * The wall symbol (from enum storage)
     *
     * @return Wall symbol
     */
    public char getSymbol() {
        return Symbol.WALL.getSymbol();
    }

    /**
     * Can't be moved on top of
     *
     * @return false
     */
    public boolean canMoveOnTopOf() {
        return false;
    }

    /**
     * Can't be attacked
     *
     * @return false
     */
    public boolean canBeAttacked() {
        return false;
    }

    @Override
    public String toString() {
        return "WALL";
    }
}
