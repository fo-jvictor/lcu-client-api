package com.jvictor01.chat.dtos;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONObject;

@Getter
@Setter
public class FriendRequest {
    public static final String INCOMING = "in";

    private String puuid;
    private String gameName;
    private String tagLine;
    private String direction;
    private Boolean isBot;

    public FriendRequest(JSONObject json) {
        this.puuid = json.optString("puuid");
        this.gameName = json.optString("gameName");
        this.tagLine = json.optString("tagLine");
        this.direction = json.optString("direction");
        this.isBot = Boolean.FALSE;
    }

    public boolean isIncoming() {
        return INCOMING.equalsIgnoreCase(direction);
    }
}
