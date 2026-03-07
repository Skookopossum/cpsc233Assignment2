package rw.battle;

import rw.enums.*;

import java.util.*;

/**
 * A Maximal is a Robot with a user provided WEAPON STRENGTH and ARMOR STRENGTH
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public final class Maximal extends Robot {

    /**
     * The user provided weapon strength
     */
    private final int weaponStrength;
    /**
     * The user provided armor strength
     */
    private final int armorStrength;
    /**
     * The role of the maximal
     */
    private final Role role;

    public Maximal(char symbol, String name, int health, Role role, int weaponStrength, int armorStrength) {
        //TODO: Finish
    }

    /**
     * The weapon strength of Maximal is from user value
     *
     * @return The weapon strength of maximal is from user value
     */
    @Override
    public int weaponStrength() {
        return weaponStrength;
    }

    /**
     * The armor strength of Maximal is from user value
     *
     * @return The armor strength of maximal is from user value
     */
    @Override
    public int armorStrength() {
        return armorStrength;
    }

    /**
     * The role of Maximal is from user value
     *
     * @return The role of maximal is from user value
     */
    public Role role() {
        return role;
    }

    @Override
    public String toString() {
        return super.toString() + "\t" + role + "\t" + weaponStrength + "\t" + armorStrength;
    }

    @Override
    public Direction chooseMove(Battle local) {
        //TODO: Finish
        return Direction.STAY;
    }

    @Override
    public Robot attackWho(Battle local) {
        //TODO: Finish
        return null;
    }
}
