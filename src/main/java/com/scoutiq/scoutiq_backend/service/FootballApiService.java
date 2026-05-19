package com.scoutiq.scoutiq_backend.service;

import com.scoutiq.scoutiq_backend.dto.FixturesDTO;
import com.scoutiq.scoutiq_backend.dto.StandingsDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class FootballApiService {

    private final RestTemplate restTemplate;

    @Value("${FOOTBALL_API_KEY}")
    private String apiKey;

    @Value("${FOOTBALL_API_URL}")
    private String apiUrl;

    public FootballApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // STANDINGS
    @Cacheable(value = "standings", key = "#leagueCode")
    public StandingsDTO getStandings(String leagueCode) {

        String url = apiUrl + "/competitions/" + leagueCode + "/standings";
        Map body = callApi(url);

        StandingsDTO dto = new StandingsDTO();

        // Competition name
        Map competition = (Map) body.get("competition");
        dto.setCompetition((String) competition.get("name"));

        // Table
        List<Map> standings = (List<Map>) body.get("standings");
        List<Map> table = (List<Map>) standings.get(0).get("table");

        List<StandingsDTO.TeamStanding> teamList = table.stream().map(t -> {
            StandingsDTO.TeamStanding team = new StandingsDTO.TeamStanding();

            team.setPosition((int) t.get("position"));

            Map teamInfo = (Map) t.get("team");
            team.setTeamName((String) teamInfo.get("name"));
            team.setCrest((String) teamInfo.get("crest"));

            team.setPlayed((int) t.get("playedGames"));
            team.setWon((int) t.get("won"));
            team.setDraw((int) t.get("draw"));
            team.setLost((int) t.get("lost"));
            team.setPoints((int) t.get("points"));
            team.setGoalDifference((int) t.get("goalDifference"));

            return team;
        }).toList();

        dto.setTable(teamList);
        return dto;
    }

    // FIXTURES
    @Cacheable(
            value = "fixtures",
            key = "#leagueCode + '-' + #status",
            unless = "#status == 'IN_PLAY'"
    )
    public FixturesDTO getFixtures(String leagueCode, String status) {

        String url = apiUrl + "/competitions/" + leagueCode + "/matches?status=" + status;
        Map body = callApi(url);

        FixturesDTO dto = new FixturesDTO();
        List<Map> matches = (List<Map>) body.get("matches");

        if (matches == null || matches.isEmpty()) {
            dto.setMatches(List.of());
            return dto;
        }

        List<FixturesDTO.MatchInfo> matchList = matches.stream().map(m -> {
            FixturesDTO.MatchInfo match = new FixturesDTO.MatchInfo();

            // Basic Match Data
            match.setId((int) m.get("id"));
            match.setMatchday(m.get("matchday") != null ? (Integer) m.get("matchday") : null);
            match.setDate((String) m.get("utcDate"));
            match.setStatus((String) m.get("status"));

            // Home Team
            Map homeTeamMap = (Map) m.get("homeTeam");
            if (homeTeamMap != null) {
                FixturesDTO.TeamInfo home = new FixturesDTO.TeamInfo();
                home.setName((String) homeTeamMap.get("name"));
                home.setShortName((String) homeTeamMap.get("shortName"));
                home.setCrest((String) homeTeamMap.get("crest"));
                match.setHomeTeam(home);
            }

            // Away Team
            Map awayTeamMap = (Map) m.get("awayTeam");
            if (awayTeamMap != null) {
                FixturesDTO.TeamInfo away = new FixturesDTO.TeamInfo();
                away.setName((String) awayTeamMap.get("name"));
                away.setShortName((String) awayTeamMap.get("shortName"));
                away.setCrest((String) awayTeamMap.get("crest"));
                match.setAwayTeam(away);
            }

            // SCORE MAPPING (for LIVE and FINISHED matches)
            Map scoreMap = (Map) m.get("score");
            if (scoreMap != null) {
                FixturesDTO.ScoreInfo scoreInfo = new FixturesDTO.ScoreInfo();
                scoreInfo.setWinner((String) scoreMap.get("winner"));
                scoreInfo.setDuration((String) scoreMap.get("duration"));

                // Full Time Scores
                Map ft = (Map) scoreMap.get("fullTime");
                if (ft != null) {
                    FixturesDTO.ScoreDetail ftDetail = new FixturesDTO.ScoreDetail();
                    ftDetail.setHome((Integer) ft.get("home"));
                    ftDetail.setAway((Integer) ft.get("away"));
                    scoreInfo.setFullTime(ftDetail);
                }

                // Half Time Scores
                Map ht = (Map) scoreMap.get("halfTime");
                if (ht != null) {
                    FixturesDTO.ScoreDetail htDetail = new FixturesDTO.ScoreDetail();
                    htDetail.setHome((Integer) ht.get("home"));
                    htDetail.setAway((Integer) ht.get("away"));
                    scoreInfo.setHalfTime(htDetail);
                }

                match.setScore(scoreInfo);
            }

            return match;
        }).toList();

        dto.setMatches(matchList);
        return dto;
    }

    // TOP SCORERS
    @Cacheable(value = "scorers", key = "#leagueCode")
    public Object getTopScorers(String leagueCode) {

        String url = apiUrl + "/competitions/" + leagueCode + "/scorers";
        return callApi(url);
    }

    // COMMON API CALL
    private Map callApi(String url) {

        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Auth-Token", apiKey);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                Map.class
        );

        return response.getBody();
    }
}