package com.jvictor01.champ_select;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum SwapAnswerEnum {
    ACCEPT("accept"),
    DECLINE("decline");

    private final String value;

    SwapAnswerEnum(String value) {
        this.value = value;
    }

    public static SwapAnswerEnum getFromString(String value) {
        return Arrays.stream(values())
                .filter(swapAnswer -> swapAnswer.getValue().equals(value))
                .findFirst()
                .orElse(null);
    }

}
