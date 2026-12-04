package com.jvictor01.controllers;

import com.jvictor01.utils.Logger;

import com.jvictor01.http.Response;
import com.jvictor01.http.ResponseUtils;
import com.jvictor01.lobby.LobbyService;
import com.jvictor01.lobby.dtos.SearchState;
import com.jvictor01.matchmaking.dtos.AutoAcceptSettings;
import com.jvictor01.matchmaking.MatchmakingService;
import com.jvictor01.matchmaking.dtos.AutoAccept;
import com.jvictor01.utils.JsonBodyParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.http.HttpResponse;

public class MatchmakingController implements HttpHandler {

    private final Logger logger;
    private final LobbyService lobbyService;
    private final MatchmakingService matchmakingService;
    private final String basePath = "/api/matchmaking";

    public MatchmakingController(Logger logger) {
        this.logger = logger;
        this.lobbyService = new LobbyService(logger);
        this.matchmakingService = new MatchmakingService(logger);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS, PUT");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");

        String subpath = RequestRouteHelper.getSubpathByBaseRoute(basePath, exchange.getRequestURI().getRawPath());

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        try {
            if ("/search-state".equals(subpath)) {
                Response<SearchState> response = lobbyService.getLobbySearchState();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/search".equals(subpath)) {
                HttpResponse<String> response = lobbyService.matchmakingSearch();
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if ("/cancel".equals(subpath)) {
                HttpResponse<String> response = lobbyService.cancelMatchmakingSearch();
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if ("/accept".equalsIgnoreCase(subpath)) {
                HttpResponse<String> stringHttpResponse = matchmakingService.postReadyCheckAccept();
                //TODO: create a service to handle the error response from LCU
                ResponseUtils.send(exchange, stringHttpResponse.statusCode(), stringHttpResponse.body());
                return;
            }

            if ("/decline".equalsIgnoreCase(subpath)) {
                HttpResponse<String> response = matchmakingService.postReadyCheckDecline();
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if ("/auto-accept".equalsIgnoreCase(subpath)) {
                if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                    AutoAccept autoAccept = JsonBodyParser.toDto(exchange, AutoAccept::new);
                    AutoAcceptSettings.setEnabled(autoAccept.isEnabled());
                }
                ResponseUtils.send(exchange, 200, new AutoAccept(AutoAcceptSettings.isEnabled()));
                return;
            }
        } catch (Exception e) {
            logger.logError(exchange.getRequestMethod() + " " + exchange.getRequestURI(), e);
            throw e;
        }
    }
}

