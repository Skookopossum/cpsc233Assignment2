package rw.enums;

/**
 * Enumeration of roles
 *
 * @author Jonathan Hudson
 * @version 1.0
 */
public enum Role {
    //3 types, leader, defender, scout
    LEADER, DEFENDER, SCOUT;

    /**
     * Helper to look up a matching role based on a single character that is first letter of name
     *
     * @param type The char that is the first letter of role(upper case)
     * @return The enum type of the role
     */
    public static Role getRole(char type) {
        if (type == 'D') {
            return DEFENDER;
        } else if (type == 'L') {
            return LEADER;
        } else if (type == 'S') {
            return SCOUT;
        } else {
            throw new IllegalArgumentException("Role " + type + " is not valid (D)efender/(L)eader/(S)cout)!");
        }
    }
}
