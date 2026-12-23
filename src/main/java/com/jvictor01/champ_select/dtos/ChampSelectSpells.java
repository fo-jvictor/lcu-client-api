package com.jvictor01.champ_select.dtos;

import lombok.Getter;
import org.json.JSONObject;

@Getter
public class ChampSelectSpells {
    private int spell1Id;
    private int spell2Id;

    public ChampSelectSpells(JSONObject json) {
        this.spell1Id = json.getInt("spell1Id");
        this.spell2Id = json.getInt("spell2Id");
    }
}
