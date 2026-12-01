package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class SuggestedPlayer {
    private String reason;
    private Long summonerId;
    private String summonerName;

    public SuggestedPlayer(String reason, Long summonerId, String summonerName) {
        this.reason = reason;
        this.summonerId = summonerId;
        this.summonerName = summonerName;
    }

    public SuggestedPlayer() {
    }

}
