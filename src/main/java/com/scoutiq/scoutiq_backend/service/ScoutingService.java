package com.scoutiq.scoutiq_backend.service;

import com.scoutiq.scoutiq_backend.dto.PlayerCardDTO;
import com.scoutiq.scoutiq_backend.dto.PlayerScoutDTO;
import com.scoutiq.scoutiq_backend.entity.PlayerSeasonStats;
import com.scoutiq.scoutiq_backend.mapper.PlayerMapper;
import com.scoutiq.scoutiq_backend.repository.PlayerSeasonStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScoutingService {

    private final PlayerSeasonStatsRepository statsRepository;
    

    // READ - Get only player Card (short)
    @Cacheable(value = "playersByLeague", key = "#league")
    public List<PlayerCardDTO> getByLeague(String league) {
        System.out.println("Fetching from DB for league: " + league);
        return statsRepository.findByClubLeagueOrderByClubNameAsc(league)
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // READ - Get only player Card (short) by position
    public List<PlayerCardDTO> getByPrimaryPosition(
            String primaryPosition,
            String league
    ) {
        Sort sort = Sort.by("club.name").ascending();

        List<PlayerSeasonStats> stats;

        if (league != null && !league.isEmpty()) {
            // Filter by both position AND league
            stats = statsRepository.findByPlayerPrimaryPositionAndClubLeague(
                    primaryPosition,
                    league,
                    sort
            );
        } else {
            // Filter by position only
            stats = statsRepository.findByPlayerPrimaryPosition(
                    primaryPosition,
                    sort
            );
        }

        return stats.stream()
                .map(PlayerMapper::toCardDTO)
                .toList();
    }

    //READ - Get full scouting profile BY ID
    @Cacheable(value = "playerProfile", key = "#playerId")
    public PlayerScoutDTO getPlayerProfile(Integer playerId) {
        PlayerSeasonStats stats = statsRepository.findByPlayerId(playerId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return PlayerMapper.toScoutDTO(stats);
    }

    public List<PlayerCardDTO> getPlayerByNation(String nation) {

        List<PlayerSeasonStats> statsList =
                statsRepository.findByPlayerNation(nation.toUpperCase());

        return statsList.stream()
                .map(PlayerMapper::toCardDTO)
                .toList();
    }

    // UPDATE - cache when data changes
    @CacheEvict(value = "playersByLeague", key = "#stats.club.league")
    public PlayerSeasonStats updatePlayerStats(PlayerSeasonStats stats) {
        return statsRepository.save(stats);
    }


    // UPDATE - cache when data changes
    @CacheEvict(value = "playersByPrimaryPosition", key = "#stats.player.primaryPosition")
    public PlayerSeasonStats updatePrimaryPosition(PlayerSeasonStats stats) {
        return statsRepository.save(stats);
    }


    // UPDATE - player if updated in the DB
    @CachePut(value = "playerProfile", key = "#playerId")
    public PlayerScoutDTO updatePlayerProfile(Integer playerId, PlayerSeasonStats stats) {
        System.out.println("Updating player: " + playerId);
        statsRepository.save(stats);
        return PlayerMapper.toScoutDTO(stats);
    }

    @CacheEvict(value = "nation", key = "#nation.toUpperCase()")
    public void updatePlayerByNation(String nation, PlayerSeasonStats stats) {
        statsRepository.save(stats);
    }

    public List<PlayerScoutDTO> searchByName(String query) {
        String normalizedQuery = flattenText(query);

        return statsRepository.findAll().stream()
                .filter(stats -> {
                    // Null check before accessing player name
                    if (stats.getPlayer() == null) return false;
                    if (stats.getPlayer().getName() == null) return false;
                    return flattenText(stats.getPlayer().getName()).contains(normalizedQuery);
                })
                .limit(10)
                .map(PlayerMapper::toScoutDTO)
                .collect(Collectors.toList());
    }

    private String flattenText(String text) {
        if (text == null) return "";
        String nfdNormalizedString = Normalizer.normalize(text, Normalizer.Form.NFD);
        return nfdNormalizedString
                .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "")
                .toLowerCase();
    }

    public List<PlayerCardDTO> getNames(String query) {
        String normalizedQuery = flattenText(query);

        return statsRepository.findAll().stream()  // ✅ findAll() not findByNameContainingIgnoreCase()
                .filter(player -> {
                    if (player.getPlayer().getName() == null) return false;
                    return flattenText(player.getPlayer().getName()).contains(normalizedQuery);
                })
                .limit(5)
                .map(player -> PlayerMapper.toCardDTO(player))
                .collect(Collectors.toList());
    }

    // Get all players as cards
    public List<PlayerCardDTO> getAllPlayers() {
        return statsRepository.findAll()
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Filter by role
    public List<PlayerCardDTO> getByRole(String role) {
        return statsRepository.findByPlayerRole(role)
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }


    // Filter by role + league
    public List<PlayerCardDTO> getByRoleAndLeague(String role, String league) {
        return statsRepository.findByPlayerRoleAndClubLeague(role, league)
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Filter by role + league + age range
    public List<PlayerCardDTO> filterPlayers(String role, String league,
                                             Integer minAge, Integer maxAge) {
        return statsRepository
                .findByPlayerRoleAndClubLeagueAndPlayerAgeBetween(
                        role, league, minAge, maxAge)
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Top scorers
    public List<PlayerCardDTO> getTopScorers() {
        return statsRepository.findAllByOrderByGoalsDesc()
                .stream()
                .limit(20)
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Top scorers in a league
    public List<PlayerCardDTO> getTopScorersByLeague(String league) {
        return statsRepository.findByClubLeagueOrderByGoalsDesc(league)
                .stream()
                .limit(20)
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Young talents
    public List<PlayerCardDTO> getYoungTalents(Integer maxAge) {
        return statsRepository.findByPlayerAgeLessThanOrderByGoalsDesc(maxAge)
                .stream()
                .limit(20)
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Players by club
    public List<PlayerCardDTO> getByClub(Integer clubId) {
        return statsRepository.findByClubId(clubId)
                .stream()
                .map(PlayerMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Compare players
    public List<PlayerScoutDTO> comparePlayers(List<Integer> playerIds) {
        return playerIds.stream()
                .map(id -> statsRepository.findByPlayerId(id)
                        .stream()
                        .findFirst()
                        .orElse(null))
                .filter(stats -> stats != null)
                .map(PlayerMapper::toScoutDTO)
                .collect(Collectors.toList());
    }
}