package com.jvictor01.controllers;

import com.jvictor01.champ_select.ChampionIdEnum;
import com.jvictor01.http.Response;
import com.jvictor01.http.ResponseUtils;
import com.jvictor01.lobby.LCULobbyPositionType;
import com.jvictor01.lobby.MapIdEnum;
import com.jvictor01.runes.RunesService;
import com.jvictor01.runes.dtos.RecommendedRunePage;
import com.jvictor01.runes.dtos.RunePage;
import com.jvictor01.runes.dtos.RuneRecommendation;
import com.jvictor01.runes.dtos.SelectRunePage;
import com.jvictor01.utils.JsonBodyParser;
import com.jvictor01.utils.Logger;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.http.HttpResponse;
import java.util.List;

public class RunesController implements HttpHandler {
    private final Logger logger;
    private final RunesService runesService;
    private final String basePath = "/api/runes";

    public RunesController(Logger logger) {
        this.logger = logger;
        this.runesService = new RunesService(logger);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
        exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, OPTIONS");
        exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "*");

        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            return;
        }

        try {
            String subpath = RequestRouteHelper.getSubpathByBaseRoute(basePath, exchange.getRequestURI().getRawPath());
            String method = exchange.getRequestMethod();

            if ("/pages".equals(subpath) && "GET".equalsIgnoreCase(method)) {
                Response<List<RunePage>> response = runesService.getRunePages();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/current-page".equals(subpath) && "GET".equalsIgnoreCase(method)) {
                Response<RunePage> response = runesService.getCurrentRunePage();
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/current-page".equals(subpath) && "PUT".equalsIgnoreCase(method)) {
                SelectRunePage page = JsonBodyParser.toDto(exchange, SelectRunePage::new);
                HttpResponse<String> response = runesService.selectPage(page.getId());
                ResponseUtils.send(exchange, response.statusCode(), response.body());
                return;
            }

            if (subpath.matches("/recommended/\\d+/[A-Z]+/\\d+")) {
                String[] params = subpath.split("/");
                ChampionIdEnum champion = ChampionIdEnum.getFromId(Integer.parseInt(params[2]));
                LCULobbyPositionType position = LCULobbyPositionType.getFromString(params[3]);
                MapIdEnum map = MapIdEnum.getFromId(Integer.parseInt(params[4]));

                Response<List<RuneRecommendation>> response = runesService.getRecommendedPages(champion, position, map);
                ResponseUtils.send(exchange, response.getStatusCode(), response.getBody());
                return;
            }

            if ("/recommended".equals(subpath) && "POST".equalsIgnoreCase(method)) {
                RecommendedRunePage page = JsonBodyParser.toDto(exchange, RecommendedRunePage::new);
                HttpResponse<String> response = runesService.selectRecommendedPage(page);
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
