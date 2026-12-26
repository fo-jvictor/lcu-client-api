package com.jvictor01.chat;

import com.jvictor01.chat.dtos.FriendRequest;
import com.jvictor01.http.HttpMethods;
import com.jvictor01.http.HttpWebClient;
import com.jvictor01.http.Response;
import com.jvictor01.summoners.SummonerService;
import com.jvictor01.utils.Logger;
import org.json.JSONArray;

import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class FriendRequestService {
    public static final long BOT_MAX_SUMMONER_LEVEL = 5;

    private final HttpWebClient httpWebClient;
    private final SummonerService summonerService;

    public FriendRequestService(Logger logger) {
        this.httpWebClient = new HttpWebClient(logger);
        summonerService = new SummonerService(logger);
    }

    public Response<List<FriendRequest>> getFriendRequests() {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(ChatEndpoints.FRIEND_REQUESTS, HttpMethods.GET);
        if (!isSuccess(response.statusCode())) {
            return new Response<>(response.statusCode(), List.of());
        }

        JSONArray json = new JSONArray(response.body());
        List<FriendRequest> friendRequests = new ArrayList<>();

        for (int i = 0; i < json.length(); i++) {
            FriendRequest friendRequest = new FriendRequest(json.getJSONObject(i));
            boolean isBot = tagBotFriendRequest(friendRequest);
            friendRequest.setIsBot(isBot);
            friendRequests.add(friendRequest);
        }
        return new Response<>(response.statusCode(), friendRequests);
    }

    public Response declineFriendRequestByPuuid(String puuid) {
        HttpResponse<String> response = httpWebClient.buildRequestForLcu(
                ChatEndpoints.FRIEND_REQUEST_BY_PUUID + puuid, HttpMethods.DELETE);

        return new Response<>(response.statusCode(), null);
    }

    private boolean tagBotFriendRequest(FriendRequest friendRequest) {
        if (!friendRequest.isIncoming()) {
            return false;
        }

        return summonerService.getOptionalSummonerByPuuid(friendRequest.getPuuid())
                .map(summoner -> summoner.getSummonerLevel() <= BOT_MAX_SUMMONER_LEVEL)
                .orElse(true);
    }


    private boolean isSuccess(int statusCode) {
        return statusCode >= 200 && statusCode < 300;
    }
}
