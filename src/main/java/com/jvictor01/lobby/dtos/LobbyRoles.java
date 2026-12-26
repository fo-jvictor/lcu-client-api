package com.jvictor01.lobby.dtos;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.json.JSONObject;

@Getter
@Setter
@NoArgsConstructor
public class LobbyRoles {
    private String firstPreference;
    private String secondPreference;

    public LobbyRoles(JSONObject jsonObject) {
        this.firstPreference = jsonObject.getString("firstPreference");
        this.secondPreference = jsonObject.getString("secondPreference");
    }

}
