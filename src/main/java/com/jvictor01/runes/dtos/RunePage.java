package com.jvictor01.runes.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class RunePage {
    private long id;
    private String name;
    private int primaryStyleId;
    private int subStyleId;
    private List<Integer> selectedPerkIds;
    private int order;
    private Boolean isValid;
    private Boolean isTemporary;
}
