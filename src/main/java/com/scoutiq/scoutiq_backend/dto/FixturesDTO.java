package com.scoutiq.scoutiq_backend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
public class FixturesDTO {
    private List<MatchInfo> matches;

    @Data
    @NoArgsConstructor
    public static class MatchInfo {
        private int id;
        private Integer matchday;
        private String date;
        private String status;
        private TeamInfo homeTeam;
        private TeamInfo awayTeam;
        private ScoreInfo score;
    }

    @Data
    @NoArgsConstructor
    public static class ScoreInfo {
        private String winner;
        private String duration;
        private ScoreDetail fullTime;
        private ScoreDetail halfTime;
    }

    @Data
    @NoArgsConstructor
    public static class ScoreDetail {
        private Integer home;
        private Integer away;
    }

    @Data
    @NoArgsConstructor
    public static class TeamInfo {
        private String name;
        private String shortName;
        private String crest;
    }
}