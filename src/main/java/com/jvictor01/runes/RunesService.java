package com.jvictor01.runes;

import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.runes.dtos.RecommendedRunePage;
import com.jvictor01.utils.Logger;
import org.json.JSONObject;

import java.net.http.HttpResponse;

public class RunesService {
    private final Logger logger;
    private final HttpWebClient httpWebClient;

    public RunesService(Logger logger) {
        this.logger = logger;
        this.httpWebClient = new HttpWebClient(logger);
    }

    public HttpResponse<String> getPages() {
        return httpWebClient.buildRequestForLcu(RunesEndpoints.PAGES, HttpMethods.GET);
    }

    public HttpResponse<String> getCurrentPage() {
        return httpWebClient.buildRequestForLcu(RunesEndpoints.CURRENT_PAGE, HttpMethods.GET);
    }

    public HttpResponse<String> getRecommendedPages(String championId, String position, String mapId) {
        String endpoint = String.format(RunesEndpoints.RECOMMENDED_PAGES, championId, position, mapId);
        return httpWebClient.buildRequestForLcu(endpoint, HttpMethods.GET);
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
        return selectPage(new JSONObject(body).getLong("id"));
    }

}
