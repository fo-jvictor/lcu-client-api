package com.jvictor01.matchmaking.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

@Setter
@Getter
@AllArgsConstructor
public class AutoAccept {
    private boolean enabled;

    public AutoAccept(JSONObject json) {
        this.enabled = json.getBoolean("enabled");
    }

}
