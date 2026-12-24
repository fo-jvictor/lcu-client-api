package com.jvictor01.lobby;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum MapIdEnum {
    SUMMONERS_RIFT(11),
    HOWLING_ABYSS(12),
    NEXUS_BLITZ(21),
    TEAMFIGHT_TACTICS(22),
    ARENA(30),
    SWARM(33),
    BRAWL(35),
    CLASSIC_RIFT(453);

    private final int id;

    MapIdEnum(int id) {
        this.id = id;
    }

    public static MapIdEnum getFromId(int id) {
        return Arrays.stream(values())
                .filter(map -> map.getId() == id)
                .findFirst()
                .orElse(null);
    }

}
