package com.jvictor01.lobby.team_builder.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ChatDetails {
    private String multiUserChatId;
    private String multiUserChatPassword;
    private MucJwtDto mucJwtDto;
}
