package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Action {
    private int id;
    private int actorCellId;
    private int championId;
    private String type;
    private boolean completed;
    @JsonProperty("isAllyAction")
    private boolean allyAction;
    @JsonProperty("isInProgress")
    private boolean inProgress;
}
