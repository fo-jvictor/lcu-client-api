package com.jvictor01.champ_select;

import com.jvictor01.champ_select.dtos.ChampSelectAction;
import com.jvictor01.champ_select.dtos.ChampSelectSpells;
import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.utils.Logger;

import java.net.http.HttpResponse;

public class ChampSelectService {
    private final Logger logger;
    private final HttpWebClient httpWebClient;

    public ChampSelectService(Logger logger) {
        this.logger = logger;
        this.httpWebClient = new HttpWebClient(logger);
    }

    public HttpResponse<String> getSession() {
        return httpWebClient.buildRequestForLcu(ChampSelectEndpoints.SESSION, HttpMethods.GET);
    }

    public HttpResponse<String> getPickableChampions() {
        return httpWebClient.buildRequestForLcu(ChampSelectEndpoints.PICKABLE_CHAMPIONS, HttpMethods.GET);
    }

    public HttpResponse<String> getBannableChampions() {
        return httpWebClient.buildRequestForLcu(ChampSelectEndpoints.BANNABLE_CHAMPIONS, HttpMethods.GET);
    }

    public HttpResponse<String> updateAction(String actionId, ChampSelectAction action) {
        logger.log("Champ select action sent: id=" + actionId
                + " champion=" + action.getChampionId()
                + " completed=" + action.isCompleted());

        String endpoint = String.format(ChampSelectEndpoints.ACTION_BY_ID, actionId);
        return httpWebClient.buildRequestForLcu(endpoint, HttpMethods.PATCH, action);
    }

    public HttpResponse<String> updateSpells(ChampSelectSpells spells) {
        logger.log("Champ select spells sent: spell1=" + spells.getSpell1Id() + " spell2=" + spells.getSpell2Id());
        return httpWebClient.buildRequestForLcu(ChampSelectEndpoints.MY_SELECTION, HttpMethods.PATCH, spells);
    }

}
