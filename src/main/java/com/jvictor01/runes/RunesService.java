package com.jvictor01.runes;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jvictor01.champ_select.ChampionIdEnum;
import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.http.Response;
import com.jvictor01.lobby.LCULobbyPositionType;
import com.jvictor01.lobby.MapIdEnum;
import com.jvictor01.runes.dtos.RecommendedRunePage;
import com.jvictor01.runes.dtos.RunePage;
import com.jvictor01.runes.dtos.RuneRecommendation;
import com.jvictor01.utils.Logger;
import org.json.JSONObject;

import java.net.http.HttpResponse;
import java.util.List;

public class RunesService {
    private final Logger logger;
    private final HttpWebClient httpWebClient;
    private final ObjectMapper objectMapper;

    public RunesService(Logger logger) {
        this.logger = logger;
        this.httpWebClient = new HttpWebClient(logger);
        this.objectMapper = new ObjectMapper();
    }

    public Response<List<RunePage>> getRunePages() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(RunesEndpoints.PAGES, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            List<RunePage> runePages = objectMapper.readValue(response.body(), new TypeReference<>() {
            });
            return new Response<>(200, runePages);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Response<RunePage> getCurrentRunePage() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(RunesEndpoints.CURRENT_PAGE, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            RunePage runePage = objectMapper.readValue(response.body(), RunePage.class);
            return new Response<>(200, runePage);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Response<List<RuneRecommendation>> getRecommendedPages(ChampionIdEnum champion, LCULobbyPositionType position, MapIdEnum map) {
        String recommendedPages = String.format(RunesEndpoints.RECOMMENDED_PAGES, champion.getId(), position.name(), map.getId());
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(recommendedPages, HttpMethods.GET);
        if (response.statusCode() != 200) {
            return new Response<>(response.statusCode(), null);
        }

        try {
            List<RuneRecommendation> runeRecommendations = objectMapper.readValue(response.body(), new TypeReference<>() {
            });
            return new Response<>(200, runeRecommendations);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public HttpResponse<String> selectPage(long pageId) {
        logger.log("Rune page selected: id=" + pageId);
        return httpWebClient.buildRequestForLcu(RunesEndpoints.CURRENT_PAGE, HttpMethods.PUT, pageId);
    }

    public HttpResponse<String> selectRecommendedPage(RecommendedRunePage page) {
        logger.log("Recommended runes selected: name=" + page.getName()
                + " champion=" + page.getRecommendationChampionId()
                + " perks=" + page.getSelectedPerkIds());

        HttpResponse<String> response = httpWebClient.buildRequestForLcu(RunesEndpoints.PAGES, HttpMethods.POST, page);
        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            return response;
        }

        String body = response.body();
        long pageId = new JSONObject(body).getLong("id");
        return selectPage(pageId);
    }

}
