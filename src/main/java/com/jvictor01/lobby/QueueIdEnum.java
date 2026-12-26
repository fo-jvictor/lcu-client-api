package com.jvictor01.lobby;

import lombok.Getter;

import java.util.Arrays;

@Getter
public enum QueueIdEnum {
    //TODO: Add all queue ids
    ARAM(450, "Aram"),
    ARAM_DESORDEM(2400, "Aram Desordem"),
    RANKED_FLEX(440, "Ranked Flex"),
    RANKED_SOLO_DUO(420, "Ranked Solo Duo"),
    ARENA(1700, "Arena"),
    NORMAL_BLIND(430, "Normal Game às Cegas"),
    NORMAL_DRAFT(400, "Normal Game Alternada"),
    ONE_FOR_ALL(1020, "Todos Por Um"),
    ARURF(900, "ARURF"),
    SWIFTPLAY(480, "Jogo Dinâmico"),
    CLASSICO(4310, "Clássico"),
    CLASSICO_BOTS(4320, "Clássico contra Bots"),
    ARENA_BRAVURA(1740, "Arena da Bravura"),
    CLASH(700, "Clash"),
    CLASH_ARAM(720, "Clash Aram"),
    BOTS_INTRODUCAO(870, "Bots Introdução"),
    BOTS_INICIANTE(880, "Bots Iniciante"),
    BOTS_INTERMEDIARIO(890, "Bots Intermediário"),
    TFT_NORMAL(1090, "TFT Normal"),
    TFT_RANKED(1100, "TFT Ranked"),
    TFT_DOUBLE_UP(1160, "TFT Duplas Dinâmicas"),
    URF(1900, "URF"),
    ULTBOOK(1400, "Livro Supremo de Ultimates"),
    NEXUS_BLITZ(1300, "Blitz do Nexus"),
    BRAWL(2300, "Treta"),

    //Custom games are not manageable by LCU apis but for RTMP
    CUSTOM_BLIND(3100, "Personalizada às Cegas"),
    CUSTOM_DRAFT(3110, "Personalizada Alternada"),
    CUSTOM_ALL_RANDOM(3120, "Personalizada Todos Aleatórios"),
    CUSTOM_TOURNAMENT_DRAFT(3130, "Personalizada Alternada para Torneios"),
    PRACTICE_TOOL(3140, "Modo de Treino"),
    CUSTOM_ARAM_BLIND(3200, "Aram Personalizada às Cegas"),
    CUSTOM_ARAM_DRAFT(3210, "Aram Personalizada Alternada"),
    CUSTOM_ARAM_ALL_RANDOM(3220, "Aram Personalizada Todos Aleatórios"),
    CUSTOM_ARAM_TOURNAMENT_DRAFT(3230, "Aram Personalizada Alternada para Torneios"),
    CUSTOM_CLASSICO_BLIND(3260, "Clássico Personalizada às Cegas"),
    CUSTOM_CLASSICO_DRAFT(3262, "Clássico Personalizada Alternada"),
    CUSTOM_ARAM_DESORDEM(3270, "Aram Desordem Personalizada");

    private final int id;
    private final String friendlyQueueName;

    QueueIdEnum(int id, String friendlyQueueName) {
        this.id = id;
        this.friendlyQueueName = friendlyQueueName;
    }

    public static QueueIdEnum getFromId(int queueId) {
        return Arrays.stream(QueueIdEnum.values())
                .filter(queueIdEnum -> queueIdEnum.getId() == queueId)
                .findFirst()
                .orElse(null);
    }

}
