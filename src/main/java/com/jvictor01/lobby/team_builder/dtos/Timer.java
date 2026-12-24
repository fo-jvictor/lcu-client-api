package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Timer {
    private String phase;
    private int adjustedTimeLeftInPhase;
    private int totalTimeInPhase;
    private long internalNowInEpochMs;
    @JsonProperty("isInfinite")
    private boolean infinite;
}
