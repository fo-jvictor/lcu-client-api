package com.jvictor01.controllers;

import com.jvictor01.utils.Logger;

import com.jvictor01.gameflow.GameflowService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;

public class GameFlowController implements HttpHandler {
    private final Logger logger;
    private final GameflowService gameflowService;
    private final String basePath = "/api/gameflow";

    public GameFlowController(Logger logger) {
        this.logger = logger;
        this.gameflowService = new GameflowService(logger);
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
            if ("/session".equalsIgnoreCase(subpath)) {
                exchange.getResponseHeaders().set("Content-Type", "application/json");
                String gameFlowSession = gameflowService.getGameFlowSession();
                String jsonResponse = "{\"phase\": \"" + gameFlowSession + "\"}";
                byte[] responseBytes = jsonResponse.getBytes();
                exchange.sendResponseHeaders(200, responseBytes.length);
                OutputStream responseBody = exchange.getResponseBody();
                responseBody.write(responseBytes);
                responseBody.close();
            }
        } catch (Exception e) {
            logger.logError(exchange.getRequestMethod() + " " + exchange.getRequestURI(), e);
            throw e;
        }
    }

}
