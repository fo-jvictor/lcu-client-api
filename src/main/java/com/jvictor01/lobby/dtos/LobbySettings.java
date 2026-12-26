package com.jvictor01.lobby.dtos;

import lombok.Data;
import org.json.JSONObject;

@Data
public class LobbySettings {
    private int queueId;

    public LobbySettings(JSONObject json) {
        this.queueId = json.getInt("queueId");
    }
}
