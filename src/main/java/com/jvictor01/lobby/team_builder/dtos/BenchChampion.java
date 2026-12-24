package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class BenchChampion {
    private int championId;
    @JsonProperty("isPriority")
    private boolean priority;
}
