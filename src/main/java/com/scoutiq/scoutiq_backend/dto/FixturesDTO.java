package com.scoutiq.scoutiq_backend.dto;

import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
public class FixturesDTO implements Serializable {
    private List<MatchInfo> matches;

    @Data
    public static class MatchInfo implements Serializable {
        private int id;
        private int matchday;
        private String date;
        private String status;
        private TeamInfo homeTeam;
        private TeamInfo awayTeam;
    }

    @Data
    public static class TeamInfo implements Serializable {
        private String name;
        private String shortName;
        private String crest;
    }
}