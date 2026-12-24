package com.jvictor01.controllers;

import com.jvictor01.champ_select.ChampSelectService;
import com.jvictor01.champ_select.SwapAnswerEnum;
import com.jvictor01.champ_select.SwapTypeEnum;
import com.jvictor01.champ_select.dtos.ChampSelectAction;
import com.jvictor01.champ_select.dtos.ChampSelectSpells;
import com.jvictor01.http.Response;
import com.jvictor01.http.ResponseUtils;
import com.jvictor01.lobby.team_builder.dtos.ChampSelectSession;
import com.jvictor01.utils.JsonBodyParser;
import com.jvictor01.utils.Logger;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

public class ChampSelectController implements HttpHandler {
    private final Logger logger;
    private final ChampSelectService champSelectService;
    private final String basePath = "/api/champ-select";

    public ChampSelectController(Logger logger) {
        this.logger = logger;
        this.champSelectService = new ChampSelectService(logger);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PATCH, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        try {
            String subpath = RequestRouteHelper.getSubpathByBaseRoute(basePath, exchange.getRequestURI().getRawPath());

            if ("/session".equals(subpath)) {
                Response<ChampSelectSession> response = champSelectService.getSession();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/pickable-champions".equals(subpath)) {
                Response<List<Integer>> response = champSelectService.getPickableChampionIds();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/bannable-champions".equals(subpath)) {
                Response<List<Integer>> response = champSelectService.getBannableChampionIds();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if (subpath.matches("/actions/\\d+") && "PATCH".equalsIgnoreCase(exchange.getRequestMethod())) {
                String actionId = subpath.substring("/actions/".length());
                ChampSelectAction action = JsonBodyParser.toDto(exchange, ChampSelectAction::new);
                HttpResponse<String> response = champSelectService.updateAction(actionId, action);
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if ("/spells".equals(subpath) && "PATCH".equalsIgnoreCase(exchange.getRequestMethod())) {
                ChampSelectSpells spells = JsonBodyParser.toDto(exchange, ChampSelectSpells::new);
                HttpResponse<String> response = champSelectService.updateSpells(spells);
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if (subpath.matches("/(pick-order|position|champion)-swaps/\\d+/(accept|decline)") && "POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                String[] params = subpath.split("/");
                SwapTypeEnum swapType = SwapTypeEnum.getFromString(params[1]);
                SwapAnswerEnum answer = SwapAnswerEnum.getFromString(params[3]);
                HttpResponse<String> response = champSelectService.answerSwap(swapType, params[2], answer);
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            ResponseUtils.send(exchange, 404);
        } catch (Exception e) {
            logger.logError(exchange.getRequestMethod() + " " + exchange.getRequestURI(), e);
            throw e;
        }
    }

}
