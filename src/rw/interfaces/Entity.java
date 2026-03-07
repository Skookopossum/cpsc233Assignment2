package rw.interfaces;

/**
 * A map entity will include Walls and Robots, map entities will let us know if they can be moved on top of, or attacked
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public interface Entity {

    /**
     * Can this entity be moved on top of
     *
     * @return Boolean if true
     */
    boolean canMoveOnTopOf();

    /**
     * Can this entity be attacked
     *
     * @return Boolean if true
     */
    boolean canBeAttacked();
}
