package com.jvictor01.runes.dtos;

import lombok.Getter;
import lombok.Setter;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class RecommendedRunePage {
    private String name;
    private List<Integer> selectedPerkIds;
    private int order;
    private int primaryStyleId;
    private int subStyleId;
    private Boolean isTemporary;
    private String runeRecommendationId;
    private Boolean isRecommendationOverride;
    private int recommendationChampionId;
    private int recommendationIndex;

    public RecommendedRunePage(JSONObject json) {
        this.name = json.getString("name");
        this.order = json.getInt("order");
        this.primaryStyleId = json.getInt("primaryStyleId");
        this.subStyleId = json.getInt("subStyleId");
        this.isTemporary = true;
        this.runeRecommendationId = json.optString("runeRecommendationId", "");
        this.isRecommendationOverride = json.optBoolean("isRecommendationOverride");
        this.recommendationChampionId = json.getInt("recommendationChampionId");
        this.recommendationIndex = json.getInt("recommendationIndex");

        this.selectedPerkIds = new ArrayList<>();
        JSONArray perkIds = json.getJSONArray("selectedPerkIds");
        for (int i = 0; i < perkIds.length(); i++) {
            this.selectedPerkIds.add(perkIds.getInt(i));
        }
    }
}
