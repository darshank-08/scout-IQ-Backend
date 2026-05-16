package com.scoutiq.scoutiq_backend.dto;

import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
public class StandingsDTO implements Serializable {
    private String competition;
    private List<TeamStanding> table;

    @Data
    public static class TeamStanding implements Serializable {
        private int position;
        private String teamName;
        private String crest;
        private int played;
        private int won;
        private int draw;
        private int lost;
        private int points;
        private int goalDifference;
    }
}