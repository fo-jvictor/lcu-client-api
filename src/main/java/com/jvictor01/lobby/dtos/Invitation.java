package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class Invitation {
    private String invitationId;
    private String invitationType;
    private String state;
    private String timestamp;
    private String toPuuid;
    private long toSummonerId;
    private String toSummonerName;
}
