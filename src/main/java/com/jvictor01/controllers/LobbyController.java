package com.jvictor01.controllers;

import com.jvictor01.http.Response;
import com.jvictor01.http.ResponseUtils;
import com.jvictor01.lobby.LobbyService;
import com.jvictor01.lobby.dtos.*;
import com.jvictor01.utils.JsonBodyParser;
import com.jvictor01.utils.Logger;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.URLDecoder;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LobbyController implements HttpHandler {

    private final Logger logger;
    private final LobbyService lobbyService;
    private final String basePath = "/api/lobby";

    public LobbyController(Logger logger) {
        this.logger = logger;
        this.lobbyService = new LobbyService(logger);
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
            if ("/create".equals(subpath)) {
                LobbySettings lobbySettings = JsonBodyParser.toDto(exchange, LobbySettings::new);
                HttpResponse<String> response = lobbyService.createLobby(lobbySettings);
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if ("/play-again".equals(subpath)) {
                HttpResponse<String> response = lobbyService.playAgain();
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if ("/current-lobby".equalsIgnoreCase(subpath)) {
                Response<Lobby> currentLobby = lobbyService.getCurrentLobby();
                ResponseUtils.send(exchange, currentLobby.getStatusCode(), currentLobby.getBody());
                return;
            }

            if ("/received-invitations".equalsIgnoreCase(subpath)) {
                Response<List<ReceivedInvitation>> receivedInvitations = lobbyService.getReceivedInvitations();
                ResponseUtils.send(exchange, receivedInvitations.getStatusCode(), receivedInvitations.getBody());
                return;
            }

            if (subpath.startsWith("/received-invitations/")) {
                String[] pathParts = subpath.split("/");
                String invitationId = pathParts.length == 4 ? pathParts[2] : "";
                String action = pathParts.length == 4 ? pathParts[3] : "";

                if ("accept".equals(action)) {
                    ResponseUtils.send(exchange, lobbyService.acceptReceivedInvitation(invitationId).statusCode());
                } else if ("decline".equals(action)) {
                    ResponseUtils.send(exchange, lobbyService.declineReceivedInvitation(invitationId).statusCode());
                } else {
                    ResponseUtils.send(exchange, 404);
                }
                return;
            }

            if ("/current-game-queue".equals(subpath)) {
                Response<GameQueue> gameQueueResponse = lobbyService.getCurrentGameQueue();
                ResponseUtils.send(exchange, gameQueueResponse.getStatusCode(), gameQueueResponse.getBody());
                return;
            }

            if ("/suggested-players".equalsIgnoreCase(subpath)) {
                Response<List<SuggestedPlayer>> suggestedPlayers = lobbyService.getSuggestedPlayers();
                ResponseUtils.send(exchange, suggestedPlayers.getStatusCode(), suggestedPlayers.getBody());
                return;
            }

            if ("/available-queues".equals(subpath)) {
                Response<List<GameQueue>> availableGameQueues = lobbyService.getAvailableGameQueues();
                ResponseUtils.send(exchange, availableGameQueues.getStatusCode(), availableGameQueues.getBody());
                return;
            }

            if (subpath.contains("/update-positions-preference")) {
                LobbyRoles lobbyRoles = JsonBodyParser.toDto(exchange, LobbyRoles::new);
                HttpResponse<String> response = lobbyService.updatePositionPreferences(lobbyRoles);
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if (subpath.contains("/player-slots")) {
                Response<LobbyRoles> lobbyRoles = lobbyService.getPlayerSlots();
                ResponseUtils.send(exchange, lobbyRoles.getStatusCode(), lobbyRoles);
                return;
            }

            if ("/invitations".contains(subpath)) {
                Response<List<Invitation>> invitations = lobbyService.getInvitations();
                ResponseUtils.send(exchange, invitations.getStatusCode(), invitations);
                return;
            }

            if ("/invite-summoner".contains(subpath)) {
                String rawQuery = exchange.getRequestURI().getRawQuery();
                Map<String, String> nicknameAndTagline = getNicknameAndTagLineFromParams(rawQuery);
                String nickname = nicknameAndTagline.get("nickname");
                String tag = nicknameAndTagline.get("tagLine");
                HttpResponse<String> response = lobbyService.postInvitationByNickname(nickname, tag);
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if ("/invite-summoner-by-id".contains(subpath)) {
                String rawQuery = exchange.getRequestURI().getRawQuery();
                String[] splittedUri = rawQuery.split("=");
                String summonerId = splittedUri[1];
                HttpResponse<String> response = lobbyService.postInvitationBySummonerId(summonerId);
                ResponseUtils.send(exchange, response.statusCode());
                return;
            }

            if ("/remove-summoner".contains(subpath)) {
                String rawQuery = exchange.getRequestURI().getRawQuery();
                String[] splittedUri = rawQuery.split("=");
                String summonerId = splittedUri[1];
                HttpResponse<String> response = lobbyService.kickSummonerBySummonerId(summonerId);
                ResponseUtils.send(exchange, response.statusCode());
            }
        } catch (Exception e) {
            logger.logError(exchange.getRequestMethod() + " " + exchange.getRequestURI(), e);
            throw e;
        }
    }

    private Map<String, String> getNicknameAndTagLineFromParams(String query) {
        Map<String, String> queryParams = new HashMap<>();
        if (query == null) {
            throw new RuntimeException("query must not be empty");
        }

        String[] pairs = query.split("&");
        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            if (keyValue.length == 2) {
                queryParams.put(
                        URLDecoder.decode(keyValue[0], StandardCharsets.UTF_8),
                        URLDecoder.decode(keyValue[1], StandardCharsets.UTF_8)
                );
            }
        }

        return queryParams;
    }

}
