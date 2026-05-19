package com.scoutiq.scoutiq_backend.controller;

import com.scoutiq.scoutiq_backend.dto.FixturesDTO;
import com.scoutiq.scoutiq_backend.dto.StandingsDTO;
import com.scoutiq.scoutiq_backend.service.FootballApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api/football")
public class FootballApiController {

    private final FootballApiService footballApiService;

    public FootballApiController(FootballApiService footballApiService) {
        this.footballApiService = footballApiService;
    }

    @GetMapping("/standings/{leagueCode}")
    public ResponseEntity<StandingsDTO> getStandings(@PathVariable String leagueCode) {
        return ResponseEntity.ok(footballApiService.getStandings(leagueCode));
    }

    @GetMapping("/fixtures/{leagueCode}")
    public ResponseEntity<FixturesDTO> getFixtures(
            @PathVariable String leagueCode,
            @RequestParam(required = false, defaultValue = "SCHEDULED") String status // Add this
    ) {
        return ResponseEntity.ok(footballApiService.getFixtures(leagueCode, status));
    }
}