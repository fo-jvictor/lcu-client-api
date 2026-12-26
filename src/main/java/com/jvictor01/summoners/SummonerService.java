package com.jvictor01.summoners;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.summoners.dtos.BackgroundImageRequest;
import com.jvictor01.summoners.dtos.Summoner;
import com.jvictor01.utils.Logger;
import org.json.JSONObject;

import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class SummonerService {
    private final ObjectMapper objectMapper;
    private final HttpWebClient httpWebClient;
    private final Logger logger;

    public SummonerService(Logger logger) {
        this.objectMapper = new ObjectMapper();
        this.httpWebClient = new HttpWebClient(logger);
        this.logger = logger;
    }

    public HttpResponse<String> changeSummonerBackgroundProfileImage(BackgroundImageRequest backgroundImageRequest) {
        return httpWebClient.buildRequestForLcu(SummonerEndpoints.SUMMONER_PROFILE_BACKGROUND, HttpMethods.POST, backgroundImageRequest);
    }

    //nickname format is: ingamename#tag
    public Summoner[] getSummonerDetailsByNickname(String nickname) {
        List<String> requestBody = Collections.singletonList(nickname);
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(SummonerEndpoints.SUMMONER_DETAILS, HttpMethods.POST, requestBody);

        try {
            return objectMapper.readValue(response.body(), Summoner[].class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }


    public Summoner getSummonerByPuuid(String puuid) {
        return getOptionalSummonerByPuuid(puuid)
                .orElseThrow(() -> new SummonerNotFoundException("Summoner not found by puuid: " + puuid));
    }


    public Optional<Summoner> getOptionalSummonerByPuuid(String puuid) {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(SummonerEndpoints.SUMMONER_BY_PUUID + puuid, HttpMethods.GET);
        if (response.statusCode() == 404) {
            return Optional.empty();
        }
        try {
            return Optional.of(objectMapper.readValue(response.body(), Summoner.class));
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public Summoner getSummonerById(Long id) {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(SummonerEndpoints.SUMMONER_BY_ID + id, HttpMethods.GET);
        try {
            return objectMapper.readValue(response.body(), Summoner.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    //Change riot id bypassing email validation
    public void changeRiotId(String newNickname, String newTagLine) {
        String requestBody = null;
        Summoner summoner = new Summoner();
        summoner.setGameName(newNickname);
        summoner.setTagLine(newTagLine);

        try {
            requestBody = objectMapper.writeValueAsString(summoner);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        HttpResponse<String> response = httpWebClient.buildRequestForLcu(SummonerEndpoints.CHANGE_RIOT_ID, HttpMethods.POST, requestBody);
        System.out.println(response.body());

    }

    public Summoner loadOwnSummonerDetails() {
        HttpResponse<String> stringHttpResponse = httpWebClient.buildRequestForLcu(SummonerEndpoints.CURRENT_SUMMONER, HttpMethods.GET);
        logger.log("loadOwnSummonerDetails call: " + stringHttpResponse.toString());
        JSONObject jsonObject = new JSONObject(stringHttpResponse.body());
        return new Summoner(jsonObject);
    }
}
