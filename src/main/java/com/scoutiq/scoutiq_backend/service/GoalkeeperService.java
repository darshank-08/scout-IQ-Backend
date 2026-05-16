package com.scoutiq.scoutiq_backend.service;

import com.scoutiq.scoutiq_backend.dto.GoalkeeperCardDTO;
import com.scoutiq.scoutiq_backend.dto.GoalkeeperScoutDTO;
import com.scoutiq.scoutiq_backend.entity.GoalkeeperSeasonStats;
import com.scoutiq.scoutiq_backend.mapper.GoalkeeperMapper;
import com.scoutiq.scoutiq_backend.repository.GoalkeeperSeasonStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GoalkeeperService {

    private final GoalkeeperSeasonStatsRepository gkRepository;

    // Get full scouting profile
    public GoalkeeperScoutDTO getGoalkeeperProfile(Integer playerId) {
        GoalkeeperSeasonStats stats = gkRepository.findByPlayerId(playerId)
                .stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Goalkeeper not found"));

        return GoalkeeperMapper.toScoutDTO(stats);
    }

    // Get all goalkeepers
    public List<GoalkeeperCardDTO> getAllGoalkeepers() {
        return gkRepository.findAll()
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Search by name
    public List<GoalkeeperCardDTO> searchByName(String name) {
        return gkRepository.findByPlayerNameContainingIgnoreCase(name)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Get by league
    public List<GoalkeeperCardDTO> getByLeague(String league) {
        return gkRepository.findByClubLeague(league)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Get by nation
    public List<GoalkeeperCardDTO> getByNation(String nation) {
        return gkRepository.findByPlayerNation(nation)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Get by age range
    public List<GoalkeeperCardDTO> getByAgeRange(Integer minAge, Integer maxAge) {
        return gkRepository.findByPlayerAgeBetween(minAge, maxAge)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Get by club
    public List<GoalkeeperCardDTO> getByClub(Integer clubId) {
        return gkRepository.findByClubId(clubId)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Filter by league + age
    public List<GoalkeeperCardDTO> filterGoalkeepers(String league, Integer minAge, Integer maxAge) {
        return gkRepository.findByClubLeagueAndPlayerAgeBetween(league, minAge, maxAge)
                .stream()
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    public List<GoalkeeperCardDTO> getTopBySavePercentage(int limit) {
        return gkRepository.findByMatchesGreaterThanOrderBySavePercentageDesc(10)
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Top by clean sheets
    public List<GoalkeeperCardDTO> getTopByCleanSheets(int limit) {
        return gkRepository.findAllByOrderByCleanSheetsDesc()
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Top by save percentage in league
    public List<GoalkeeperCardDTO> getTopByLeagueSavePercentage(String league, int limit) {
        return gkRepository.findByClubLeagueOrderBySavePercentageDesc(league)
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Top by clean sheets in league
    public List<GoalkeeperCardDTO> getTopByLeagueCleanSheets(String league, int limit) {
        return gkRepository.findByClubLeagueOrderByCleanSheetsDesc(league)
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Best shot stoppers (PSxG+/-)
    public List<GoalkeeperCardDTO> getBestShotStoppers(int limit) {
        return gkRepository.findAllByOrderByPsxgPlusMinusDesc()
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Best sweeper keepers
    public List<GoalkeeperCardDTO> getBestSweeperKeepers(int limit) {
        return gkRepository.findAllByOrderByOpaPer90Desc()
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Best distribution
    public List<GoalkeeperCardDTO> getBestDistributors(int limit) {
        return gkRepository.findAllByOrderByPassCompletionPercentageDesc()
                .stream()
                .limit(limit)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Young talents
    public List<GoalkeeperCardDTO> getYoungTalents(Integer maxAge) {
        return gkRepository.findByPlayerAgeLessThanOrderBySavePercentageDesc(maxAge)
                .stream()
                .limit(20)
                .map(GoalkeeperMapper::toCardDTO)
                .collect(Collectors.toList());
    }

    // Compare goalkeepers
    public List<GoalkeeperScoutDTO> compareGoalkeepers(List<Integer> playerIds) {
        return playerIds.stream()
                .map(id -> gkRepository.findByPlayerId(id)
                        .stream()
                        .findFirst()
                        .orElse(null))
                .filter(stats -> stats != null)
                .map(GoalkeeperMapper::toScoutDTO)
                .collect(Collectors.toList());
    }
}