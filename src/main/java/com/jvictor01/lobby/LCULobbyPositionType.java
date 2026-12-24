package com.jvictor01.lobby;

import java.util.Arrays;

public enum LCULobbyPositionType {
    /**
     * No assigned role, like in ARAM
     */
    NONE,
    /**
     * No role selected
     */
    UNSELECTED,
    /**
     * Top lane
     */
    TOP,
    /**
     * Jungle
     */
    JUNGLE,
    /**
     * Mid lane
     */
    MIDDLE,
    /**
     * Bottom lane
     */
    BOTTOM,
    /**
     * Support
     */
    UTILITY,
    /**
     * Fill
     */
    FILL;

    public static LCULobbyPositionType getFromString(String position) {
        return Arrays.stream(values())
                .filter(positionType -> positionType.name().equals(position))
                .findFirst()
                .orElse(null);
    }

}
