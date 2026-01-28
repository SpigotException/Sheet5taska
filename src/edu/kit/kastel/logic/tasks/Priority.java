package edu.kit.kastel.logic.tasks;

/**
 * The enum Priority.
 *
 * @author urqwq
 */
public enum Priority {
    /**
     * Hi priority.
     */
    HI,
    /**
     * Md priority.
     */
    MD,
    /**
     * Lo priority.
     */
    LO,
    /**
     * No priority.
     */
    NO;

    /**
     * Gets priority from string.
     *
     * @param input the input
     * @return the priority from string
     */
    public static Priority getPriorityFromString(String input) {
        if (input.equalsIgnoreCase("HI")) {
            return HI;
        } else if (input.equalsIgnoreCase("MD")) {
            return MD;
        } else if (input.equalsIgnoreCase("LO")) {
            return LO;
        } else {
            return null;
        }
    }
}