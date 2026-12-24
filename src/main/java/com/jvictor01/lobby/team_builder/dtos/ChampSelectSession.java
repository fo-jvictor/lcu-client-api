package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ChampSelectSession {
    private long gameId;
    private int queueId;
    private Timer timer;
    private ChatDetails chatDetails;
    private int localPlayerCellId;
    private List<TeamMember> myTeam;
    private List<TeamMember> theirTeam;
    private List<List<Action>> actions;
    private List<Trade> trades;
    private List<PickOrderSwap> pickOrderSwaps;
    private List<PickOrderSwap> positionSwaps;
    private boolean benchEnabled;
    private List<BenchChampion> benchChampions;
    private boolean allowDuplicatePicks;
    private boolean disallowBanningTeammateHoveredChampions;
    private boolean allowSkinSelection;
    private boolean allowBattleBoost;
    private int boostableSkinCount;
    private boolean allowRerolling;
    private int rerollsRemaining;
    private boolean allowLockedEvents;
    private int lockedEventIndex;
    private int counter;
    private boolean skipChampionSelect;
    @JsonProperty("isSpectating")
    private boolean spectating;
    private boolean hasSimultaneousBans;
    private boolean hasSimultaneousPicks;
}
