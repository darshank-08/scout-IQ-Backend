package com.scoutiq.scoutiq_backend.repository;

import com.scoutiq.scoutiq_backend.entity.GoalkeeperSeasonStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoalkeeperSeasonStatsRepository extends JpaRepository<GoalkeeperSeasonStats, Integer> {

    // ===== BY PLAYER =====
    List<GoalkeeperSeasonStats> findByPlayerId(Integer playerId);

    List<GoalkeeperSeasonStats> findByPlayerNameContainingIgnoreCase(String name);

    List<GoalkeeperSeasonStats> findByPlayerNation(String nation);

    List<GoalkeeperSeasonStats> findByPlayerAgeBetween(Integer minAge, Integer maxAge);

    List<GoalkeeperSeasonStats> findByPlayerAgeLessThan(Integer age);

    List<GoalkeeperSeasonStats> findByPlayerPreferredFoot(String foot);


    // ===== BY CLUB =====
    List<GoalkeeperSeasonStats> findByClubId(Integer clubId);

    List<GoalkeeperSeasonStats> findByClubName(String clubName);

    List<GoalkeeperSeasonStats> findByClubLeague(String league);


    // ===== COMBINED FILTERS =====
    List<GoalkeeperSeasonStats> findByClubLeagueAndPlayerAgeBetween(
            String league, Integer minAge, Integer maxAge
    );

    List<GoalkeeperSeasonStats> findByPlayerNationAndClubLeague(
            String nation, String league
    );


    // ===== STAT FILTERS =====

    // Save percentage
    List<GoalkeeperSeasonStats> findBySavePercentageGreaterThan(Float savePercentage);

    // Clean sheets
    List<GoalkeeperSeasonStats> findByCleanSheetsGreaterThan(Integer cleanSheets);

    // Clean sheet percentage
    List<GoalkeeperSeasonStats> findByCleanSheetPercentageGreaterThan(Float percentage);

    // Goals against per 90
    List<GoalkeeperSeasonStats> findByGoalsAgainstPer90LessThan(Float goalsAgainstPer90);

    // Saves
    List<GoalkeeperSeasonStats> findBySavesGreaterThan(Integer saves);

    // Minutes (filter out backup GKs)
    List<GoalkeeperSeasonStats> findByMinutesGreaterThan(Integer minutes);

    // PSxG plus minus (shot stopping ability)
    List<GoalkeeperSeasonStats> findByPsxgPlusMinusGreaterThan(Float psxgPlusMinus);

    // Good distribution
    List<GoalkeeperSeasonStats> findByPassCompletionPercentageGreaterThan(Float percentage);

    // Sweeper keepers
    List<GoalkeeperSeasonStats> findByOpaPer90GreaterThan(Float opaPer90);


    // ===== COMBINED STAT + LEAGUE =====

    List<GoalkeeperSeasonStats> findByClubLeagueAndSavePercentageGreaterThan(
            String league, Float savePercentage
    );

    List<GoalkeeperSeasonStats> findByClubLeagueAndCleanSheetsGreaterThan(
            String league, Integer cleanSheets
    );

    List<GoalkeeperSeasonStats> findByClubLeagueAndMinutesGreaterThan(
            String league, Integer minutes
    );


    // ===== ORDERING (TOP LISTS) =====

    // Best save percentage
    List<GoalkeeperSeasonStats> findAllByOrderBySavePercentageDesc();

    // Most clean sheets
    List<GoalkeeperSeasonStats> findAllByOrderByCleanSheetsDesc();

    // Best clean sheet percentage
    List<GoalkeeperSeasonStats> findAllByOrderByCleanSheetPercentageDesc();

    // Most saves
    List<GoalkeeperSeasonStats> findAllByOrderBySavesDesc();

    // Best goals against per 90 (lowest)
    List<GoalkeeperSeasonStats> findAllByOrderByGoalsAgainstPer90Asc();

    // Best PSxG plus minus (shot stopping)
    List<GoalkeeperSeasonStats> findAllByOrderByPsxgPlusMinusDesc();

    // Best distribution
    List<GoalkeeperSeasonStats> findAllByOrderByPassCompletionPercentageDesc();

    // Most sweeper actions
    List<GoalkeeperSeasonStats> findAllByOrderByOpaPer90Desc();


    // ===== ORDERED + FILTERED =====

    // Best save percentage by league
    List<GoalkeeperSeasonStats> findByClubLeagueOrderBySavePercentageDesc(String league);

    // Most clean sheets by league
    List<GoalkeeperSeasonStats> findByClubLeagueOrderByCleanSheetsDesc(String league);

    // Best young GKs
    List<GoalkeeperSeasonStats> findByPlayerAgeLessThanOrderBySavePercentageDesc(Integer age);

    // Best shot stoppers in league
    List<GoalkeeperSeasonStats> findByClubLeagueOrderByPsxgPlusMinusDesc(String league);

    List<GoalkeeperSeasonStats> findByMatchesGreaterThanOrderBySavePercentageDesc(Integer matches);
}