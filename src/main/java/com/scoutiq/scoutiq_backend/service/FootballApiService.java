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

    //  FIXTURES
    @Cacheable(value = "fixtures", key = "#leagueCode")
    public FixturesDTO getFixtures(String leagueCode) {

        String url = apiUrl + "/competitions/" + leagueCode + "/matches?status=SCHEDULED";
        Map body = callApi(url);

        FixturesDTO dto = new FixturesDTO();

        // Matches
        List<Map> matches = (List<Map>) body.get("matches");

        List<FixturesDTO.MatchInfo> matchList = matches.stream().map(m -> {
            FixturesDTO.MatchInfo match = new FixturesDTO.MatchInfo();

            match.setId((int) m.get("id"));
            match.setMatchday((int) m.get("matchday"));
            match.setDate((String) m.get("utcDate"));
            match.setStatus((String) m.get("status"));

            // Home Team
            Map homeTeam = (Map) m.get("homeTeam");
            FixturesDTO.TeamInfo home = new FixturesDTO.TeamInfo();
            home.setName((String) homeTeam.get("name"));
            home.setShortName((String) homeTeam.get("shortName"));
            home.setCrest((String) homeTeam.get("crest"));
            match.setHomeTeam(home);

            // Away Team
            Map awayTeam = (Map) m.get("awayTeam");
            FixturesDTO.TeamInfo away = new FixturesDTO.TeamInfo();
            away.setName((String) awayTeam.get("name"));
            away.setShortName((String) awayTeam.get("shortName"));
            away.setCrest((String) awayTeam.get("crest"));
            match.setAwayTeam(away);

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