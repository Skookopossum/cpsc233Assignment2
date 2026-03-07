package rw.battle;

import rw.enums.*;
import rw.interfaces.*;

import java.util.*;

/**
 * A PredaCon is a Robot with a set ARMOR STRENGTH and a user provided WEAPON TYPE
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public final class PredaCon extends Robot {

    /**
     * The set armor strength of a PredaCon
     */
    private static final int PREDACON_ARMOR_STRENGTH = 2;

    /**
     * The user provided weapon type
     */
    private final WeaponType weaponType;

    public PredaCon(char symbol, String name, int health, WeaponType weaponType, MovementSpeed speed) {
        //TODO: Finish
    }

    /**
     * Gets PredaCon's weapon type
     *
     * @return The PredaCon's weapon type
     */
    public WeaponType getWeaponType() {
        return this.weaponType;
    }

    /**
     * The weapon strength of PredaCon is from their weapon type
     *
     * @return The weapon strength of PredaCon is from their weapon type
     */
    @Override
    public int weaponStrength() {
        return weaponType.getWeaponStrength();
    }

    /**
     * The armor strength of PredaCon is from the stored constant
     *
     * @return The armor strength of PredaCon is from the stored constant
     */
    @Override
    public int armorStrength() {
        return PREDACON_ARMOR_STRENGTH;
    }


    @Override
    public String toString() {
        return super.toString() + "\t" + weaponType;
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
