package com.c0d3wan.initiativetracker.filemanagement.bestiary.data;

/**
 * Defines the calculation strategies available when assigning hit points to
 * bestiary monsters added into an active combat encounter.
 */
public enum HPMode {
    /** Uses the monster's static average hit point value. */
    AVERAGE("Average HP (Static)"),

    /** Evaluates or rolls hit points using the monster's hit dice formula. */
    ROLL("Rolled HP (Formula)"),

    /** Uses the maximum possible roll from the monster's hit dice formula. */
    MAX("Maximum HP"),

    /** Uses an explicit user-supplied hit point total. */
    CUSTOM("Custom HP");

    private final String displayName;

    /**
     * Constructs an {@code HPMode} constant with a human-readable UI label.
     *
     * @param displayName the formatted label shown in user interface controls
     */
    HPMode(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Retrieves the human-readable label for this HP calculation mode.
     *
     * @return the display name string
     */
    public String getDisplayName() {
        return displayName;
    }
}