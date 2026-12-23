package com.jvictor01.champ_select.dtos;

import lombok.Getter;
import org.json.JSONObject;

@Getter
public class ChampSelectAction {
    private int championId;
    private boolean completed;

    public ChampSelectAction(JSONObject json) {
        this.championId = json.getInt("championId");
        this.completed = json.getBoolean("completed");
    }
}
