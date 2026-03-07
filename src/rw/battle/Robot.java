package rw.battle;

import rw.enums.Direction;
import rw.enums.MovementSpeed;
import rw.interfaces.Drawable;
import rw.interfaces.Entity;

public abstract class Robot implements Drawable, Entity, Comparable<Robot> {

    /**
     * Allows us to generate unique IDs for each robot crated.
     */
    private static int counter = 1;
    /**
     * Entities all have a symbol for printing a battle map
     */
    private final char symbol;
    /**
     * Robots all have a name that is more detailed than the map symbol
     */
    private final String name;
    /**
     * ID to help tell each robot apart so shared symbols don't become confusing
     */
    private final int id;
    /**
     * Robots have a speed. A speed of 2 allows them to move twice each turn.
     */
    private final MovementSpeed speed;
    /**
     * Robots have a state
     */
    private State state;
    /**
     * Robots have health and at <=0 they will go from ALIVE to DEAD
     */
    private int health;

    /**
     * Create robot with given symbol and health (since class is abstract, only children can be made)
     *
     * @param symbol The symbol of robot
     * @param name   The name of the robot
     * @param health The health of the robot
     * @param speed  The speed of the robot
     */
    protected Robot(char symbol, String name, int health, MovementSpeed speed) {
        this.id = counter;
        this.symbol = symbol;
        this.name = name;
        if (health < 0) {
            throw new IllegalArgumentException("Health for robot must be >= 0. Value given was " + health + "!");
        }
        this.health = health;
        this.speed = speed;
        this.state = State.ALIVE;
        //If health was too low (<=0) then update this robot to dead
        checkDead();
        counter++;
    }

    /**
     * Reset the ID counter (for testing purposes only)
     */
    public static void resetIDCounter() {
        counter = 1;
    }

    /**
     * Get symbol of the robot
     *
     * @return The symbol for map
     */
    public final char getSymbol() {
        return symbol;
    }

    /**
     * Get name of robot
     *
     * @return The name of the robot
     */
    public String getName() {
        return name;
    }

    /**
     * Get robots health
     *
     * @return The health of robot, should be >= 0 (<=0 is DEAD)
     */
    public final int getHealth() {
        return health;
    }

    /**
     * The speed of the robot
     *
     * @return The speed of the robot
     */
    public MovementSpeed getSpeed() {
        return speed;
    }

    /**
     * Is robot ALIVE?
     *
     * @return True if state is alive (health should be > 0)
     */
    public final boolean isAlive() {
        return state == State.ALIVE;
    }

    /**
     * Is robot DEAD?
     *
     * @return True if state is dead (health should be == 0)
     */
    public final boolean isDead() {
        return !isAlive();
    }

    /**
     * Internal function to check if robot has moved from alive to dead
     */
    private void checkDead() {
        if (this.health <= 0) {
            this.state = State.DEAD;
        }
    }

    /**
     * Can only be moved on top of if dead
     *
     * @return isDead()
     */
    public final boolean canMoveOnTopOf() {
        return isDead();
    }

    /**
     * Can only be attacked if alive
     *
     * @return isAlive()
     */
    public final boolean canBeAttacked() {
        return isAlive();
    }

    /**
     * Damage the health of robot for the given positive (or 0) amount
     * We will update state of ALIVE/DEAD if health falls to <= 0
     *
     * @param damage The damage to subtract from the robot
     */
    public final void damage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage must be reported as positive (or zero) value (which is subtracted from current health)!");
        }
        this.health = Math.max(0, this.health - damage);
        checkDead();
    }

    /**
     * Returns the weapon strength of the robot based on subtype
     *
     * @return Weapon strength of robot
     */
    public abstract int weaponStrength();

    /**
     * Returns the armor strength of the robot based on subtype
     *
     * @return Armor strength of robot
     */
    public abstract int armorStrength();

    /**
     * Where does this robot want to move based on local view of battle (9x9)
     *
     * @param local The local view of the robot
     * @return The Direction the robot wants to move (presumption that robot already decided to not attack)
     */
    public abstract Direction chooseMove(Battle local);

    /**
     * Who does this robot want to attack based on local view of battle (immediate neighbors 5x5)
     *
     * @param local The local view of the robot (immediate neighbors 5x5)
     * @return The robot to attack
     */
    public abstract Robot attackWho(Battle local);

    /**
     * String version of robot that contains nothing but the CLASS and ID
     *
     * @return "CLASS(ID)" form of robot
     */
    public final String shortString() {
        return getClass().getSimpleName().substring(0, 4) + "(" + id + ")";
    }

    /**
     * String version of robot that contains CLASS(ID) SYMBOL NAME HEALTH SPEED STATE
     *
     * @return "CLASS(ID) SYMBOL NAME HEALTH SPEED STATE" form of robot
     */
    @Override
    public String toString() {
        return shortString() + "\t" + getSymbol() + "\t" + name + "\t" + health + "\t" + speed + "\t" + state;
    }

    public int compareTo(Robot r) {
        return this.id - r.id;
    }

    /**
     * Robots are either ALIVE or DEAD
     */
    private enum State {
        ALIVE, DEAD
    }

}
