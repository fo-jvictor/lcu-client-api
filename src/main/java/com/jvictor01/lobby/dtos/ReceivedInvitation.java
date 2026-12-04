package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ReceivedInvitation {
    private String invitationId;
    private String fromPuuid;
    private String fromSummonerName;
    private String state;
    private boolean canAcceptInvitation;
    private GameConfig gameConfig;
}
