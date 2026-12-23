package com.jvictor01.websockets.lcu;

public class LcuWebsocketEvents {

    //5 means we are subscribing the following string is the event we are subscribing
    public static final String LOBBY_INFORMATION = """
            [5, "OnJsonApiEvent_lol-lobby_v2_lobby"]
            """;

    //used to subscribe to all events in lcu websocket
    public static final String ON_JSON_API_EVENT = """
            [5, "OnJsonApiEvent"]
            """;

    public static final String MATCHMAKING_READY_CHECK = """
            [5, "OnJsonApiEvent_lol-matchmaking_v1_search"]
            """;

    public static final String GAMEFLOW_PHASE = """
            [5, "OnJsonApiEvent_lol-gameflow_v1_gameflow-phase"]
            """;

    public static final String LOBBY_RECEIVED_INVITATIONS = """
            [5, "OnJsonApiEvent_lol-lobby_v2_received-invitations"]
            """;

    public static final String CURRENT_RUNE_PAGE = """
            [5, "OnJsonApiEvent_lol-perks_v1_currentpage"]
            """;

    public static final String CHAMP_SELECT_SESSION = """
            [5, "OnJsonApiEvent_lol-champ-select_v1_session"]
            """;
}
