package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class SearchError {
    private int id;
    private String errorType;
    private String message;
    private long penalizedSummonerId;
    private double penaltyTimeRemaining;
}
