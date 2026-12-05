package com.jvictor01.controllers;

import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.http.ResponseUtils;
import com.jvictor01.utils.Logger;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.http.HttpResponse;

public class ClientController implements HttpHandler {
    private static final String RESTART_UX = "/riotclient/kill-and-restart-ux";
    private static final String UPDATE_STATE = "/patcher/v1/products/league_of_legends/state";
    private static final String QUIT = "/process-control/v1/process/quit";
    private static final String RECONNECT = "/lol-gameflow/v1/reconnect";

    private final Logger logger;
    private final HttpWebClient httpWebClient;
    private final String basePath = "/api/client";

    public ClientController(Logger logger) {
        this.logger = logger;
        this.httpWebClient = new HttpWebClient(logger);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        try {
            String subpath = RequestRouteHelper.getSubpathByBaseRoute(basePath, exchange.getRequestURI().getRawPath());

            if ("/restart-ui".equals(subpath)) {
                ResponseUtils.send(exchange, httpWebClient.buildRequestForLcu(RESTART_UX, HttpMethods.POST).statusCode());
                return;
            }

            if ("/update-state".equals(subpath)) {
                HttpResponse<String> response = httpWebClient.buildRequestForLcu(UPDATE_STATE, HttpMethods.GET);
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if ("/quit".equals(subpath)) {
                ResponseUtils.send(exchange, httpWebClient.buildRequestForLcu(QUIT, HttpMethods.POST).statusCode());
                return;
            }

            if ("/reconnect".equals(subpath)) {
                ResponseUtils.send(exchange, httpWebClient.buildRequestForLcu(RECONNECT, HttpMethods.POST).statusCode());
                return;
            }

            ResponseUtils.send(exchange, 404);
        } catch (Exception e) {
            logger.logError(exchange.getRequestMethod() + " " + exchange.getRequestURI(), e);
            throw e;
        }
    }

}
