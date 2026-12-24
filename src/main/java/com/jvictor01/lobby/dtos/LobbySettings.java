package com.jvictor01.lobby.dtos;

import lombok.Getter;
import org.json.JSONObject;

@Getter
public class LobbySettings {
    private int queueId;

    public LobbySettings(JSONObject json) {
        this.queueId = json.getInt("queueId");
    }

    public LobbySettings() {

    }

}
