package com.scoutiq.scoutiq_backend.controller;

import com.scoutiq.scoutiq_backend.dto.PlayerCardDTO;
import com.scoutiq.scoutiq_backend.dto.PlayerScoutDTO;
import com.scoutiq.scoutiq_backend.entity.PlayerSeasonStats;
import com.scoutiq.scoutiq_backend.service.ScoutingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scouting")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ScoutingController {

    private final ScoutingService scoutingService;

    // GET /api/scouting/players
    @GetMapping("/players")
    public ResponseEntity<List<PlayerCardDTO>> getAllPlayers() {
        return ResponseEntity.ok(scoutingService.getAllPlayers());
    }

    // GET /api/scouting/players/5
    @GetMapping("/players/{playerId}")
    public ResponseEntity<PlayerScoutDTO> getPlayerProfile(
            @PathVariable Integer playerId) {
        return ResponseEntity.ok(scoutingService.getPlayerProfile(playerId));
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerScoutDTO>> searchPlayers(

            @RequestParam(required = false, defaultValue = "") String query
    ) {
        if (query.trim().isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        List<PlayerScoutDTO> results = scoutingService.searchByName(query);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/primaryPosition")
    public ResponseEntity<List<PlayerCardDTO>> getByPrimaryPosition(
            @RequestParam(required = false, defaultValue = "") String primaryPosition,
            @RequestParam(required = false, defaultValue = "") String league
    ) {
        if (primaryPosition.trim().isEmpty()) {
            return ResponseEntity.ok(List.of());
        }

        List<PlayerCardDTO> results = scoutingService.getByPrimaryPosition(primaryPosition, league);
        return ResponseEntity.ok(results);
    }


    @GetMapping("/names")
    public ResponseEntity<List<PlayerCardDTO>> getNames(

            @RequestParam(required = false, defaultValue = "") String query
    ) {
        if (query.trim().isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        List<PlayerCardDTO> results = scoutingService.getNames(query);
        return ResponseEntity.ok(results);
    }

    // GET /api/scouting/top-scorers
    @GetMapping("/top-scorers")
    public ResponseEntity<List<PlayerCardDTO>> getTopScorers() {
        return ResponseEntity.ok(scoutingService.getTopScorers());
    }

    //IMP
    @GetMapping("/playersByLeague/{league}")
    public ResponseEntity<List<PlayerCardDTO>> getPlayersByLeague(
            @PathVariable String league) {
        return ResponseEntity.ok(scoutingService.getByLeague(league));
    }

    // GET /api/scouting/top-scorers/Premier League
    @GetMapping("/top-scorers/{league}")
    public ResponseEntity<List<PlayerCardDTO>> getTopScorersByLeague(
            @PathVariable String league) {
        return ResponseEntity.ok(scoutingService.getTopScorersByLeague(league));
    }

    // GET /api/scouting/club/5/players
    @GetMapping("/club/{clubId}/players")
    public ResponseEntity<List<PlayerCardDTO>> getPlayersByClub(
            @PathVariable Integer clubId) {
        return ResponseEntity.ok(scoutingService.getByClub(clubId));
    }

    @GetMapping("/nation")
    public ResponseEntity<List<PlayerCardDTO>> getPlayersByNation(
            @RequestParam String nation) {

        return ResponseEntity.ok(
                scoutingService.getPlayerByNation(nation)
        );
    }

}