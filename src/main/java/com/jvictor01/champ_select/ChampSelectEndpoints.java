package com.jvictor01.champ_select;

public class ChampSelectEndpoints {
    public static final String SESSION = "/lol-champ-select/v1/session";
    public static final String MY_SELECTION = "/lol-champ-select/v1/session/my-selection";
    public static final String ACTION_BY_ID = "/lol-champ-select/v1/session/actions/%s";
    public static final String PICKABLE_CHAMPIONS = "/lol-champ-select/v1/pickable-champion-ids";
    public static final String BANNABLE_CHAMPIONS = "/lol-champ-select/v1/bannable-champion-ids";
    public static final String ANSWER_SWAP = "/lol-champ-select/v1/session/%s/%s/%s";
}
