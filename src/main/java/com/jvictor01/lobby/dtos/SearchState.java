package com.jvictor01.lobby.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class SearchState {
    private LowPriorityData lowPriorityData;
    private String searchState;
    private List<SearchError> errors;
}
