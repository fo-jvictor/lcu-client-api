package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class LowPriorityData {
    private String bustedLeaverAccessToken;
    private List<Long> penalizedSummonerIds;
    private int penaltyTime;
    private int penaltyTimeRemaining;
    private String reason;

    public LowPriorityData() {
    }

}
