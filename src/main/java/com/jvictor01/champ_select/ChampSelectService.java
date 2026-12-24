package com.jvictor01.champ_select;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jvictor01.champ_select.dtos.ChampSelectAction;
import com.jvictor01.champ_select.dtos.ChampSelectSpells;
import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.http.Response;
import com.jvictor01.lobby.team_builder.dtos.ChampSelectSession;
import com.jvictor01.utils.Logger;

import java.net.http.HttpResponse;
import java.util.List;

public class ChampSelectService {
    private final Logger logger;
    private final HttpWebClient httpWebClient;
    private final ObjectMapper objectMapper;

    public ChampSelectService(Logger logger) {
        this.logger = logger;
        this.httpWebClient = new HttpWebClient(logger);
        this.objectMapper = new ObjectMapper();
    }

    public Response<ChampSelectSession> getSession() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(ChampSelectEndpoints.SESSION, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            ChampSelectSession champSelectSession = objectMapper.readValue(response.body(), ChampSelectSession.class);
            return new Response<>(200, champSelectSession);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Response<List<Integer>> getPickableChampionIds() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(ChampSelectEndpoints.PICKABLE_CHAMPIONS, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            List<Integer> championIds = objectMapper.readValue(response.body(), new TypeReference<>() {
            });
            return new Response<>(200, championIds);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Response<List<Integer>> getBannableChampionIds() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(ChampSelectEndpoints.BANNABLE_CHAMPIONS, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            List<Integer> bannableChampionIds = objectMapper.readValue(response.body(), new TypeReference<>() {
            });
            return new Response<>(200, bannableChampionIds);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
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

    public HttpResponse<String> answerSwap(SwapTypeEnum swapType, String swapId, SwapAnswerEnum answer) {
        String endpoint = String.format(ChampSelectEndpoints.ANSWER_SWAP, swapType.getValue(), swapId, answer.getValue());
        return httpWebClient.buildRequestForLcu(endpoint, HttpMethods.POST);
    }

}
