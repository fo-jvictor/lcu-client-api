package com.jvictor01.runes.dtos;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

@Getter
@Setter
public class SelectRunePage {
    private long id;

    public SelectRunePage(JSONObject json) {
        this.id = json.getLong("id");
    }
}
