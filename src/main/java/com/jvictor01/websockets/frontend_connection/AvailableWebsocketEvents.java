package com.jvictor01.websockets.frontend_connection;

public enum AvailableWebsocketEvents {
    SEARCH_STATE_QUEUE_STARTED("QUEUE STARTED"),
    SEARCH_STATE_QUEUE_ENDED("QUEUE ENDED"),
    SEARCH_STATE_MATCH_FOUND("MATCH FOUND"),
    SEARCH_STATE_MATCH_AUTO_ACCEPTED("MATCH AUTO ACCEPTED"),
    CHAMP_SELECT_STARTED("CHAMP SELECT STARTED"),
    CHAMP_SELECT_UPDATED("CHAMP SELECT UPDATED"),
    CHAMP_SELECT_ENDED("CHAMP SELECT ENDED"),
    RUNES_UPDATED("RUNES UPDATED"),
    INVITATIONS_UPDATED("INVITATIONS UPDATED"),
    LCU_CONNECTION_LOST("LCU CONNECTION LOST"),
    LCU_CONNECTION_RESTORED("LCU CONNECTION RESTORED");

    private String value;

    AvailableWebsocketEvents(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
