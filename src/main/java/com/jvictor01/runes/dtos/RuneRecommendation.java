package com.jvictor01.runes.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class RuneRecommendation {
    private String recommendationId;
    private Boolean isRecommendationOverride;
    private int primaryPerkStyleId;
    private int secondaryPerkStyleId;
    private List<Perk> perks;
}
