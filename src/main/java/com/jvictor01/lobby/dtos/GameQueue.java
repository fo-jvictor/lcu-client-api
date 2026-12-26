package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GameQueue {
    private Long id;
    private String name;
    private String description;
    private String gameMode;
    @JsonProperty("isEnabled")
    private boolean enabled;
    @JsonProperty("isVisible")
    private boolean visible;
    private boolean removalFromGameAllowed;
    private String category;
    private String gameSelectCategory;
    @JsonProperty("isCustom")
    private boolean custom;
    private String queueAvailability;
    private String type;
    private String shortName;
    private boolean showPositionSelector;

    @Override
    public String toString() {
        return "GameQueue{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", gameMode='" + gameMode + '\'' +
                ", enabled=" + enabled +
                ", visible=" + visible +
                ", removalFromGameAllowed=" + removalFromGameAllowed +
                ", type='" + type + '\'' +
                '}';
    }
}
