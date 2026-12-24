package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class TeamMember {
    private int cellId;
    private int championId;
    private int championPickIntent;
    private String assignedPosition;
    private int spell1Id;
    private int spell2Id;
    private int selectedSkinId;
    private int wardSkinId;
    private int team;
    private String playerType;
    private long summonerId;
    private String puuid;
    private String nameVisibilityType;
    private long obfuscatedSummonerId;
    private String obfuscatedPuuid;
}
