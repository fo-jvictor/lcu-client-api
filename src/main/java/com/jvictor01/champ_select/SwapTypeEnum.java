package com.jvictor01.champ_select;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum SwapTypeEnum {
    PICK_ORDER("pick-order-swaps"),
    POSITION("position-swaps"),
    CHAMPION("champion-swaps");

    private final String value;

    SwapTypeEnum(String value) {
        this.value = value;
    }

    public static SwapTypeEnum getFromString(String value) {
        return Arrays.stream(values())
                .filter(swapType -> swapType.getValue().equals(value))
                .findFirst()
                .orElse(null);
    }

}
