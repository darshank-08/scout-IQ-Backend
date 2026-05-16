package com.scoutiq.scoutiq_backend.repository;

import com.scoutiq.scoutiq_backend.entity.PlayerSeasonStats;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerSeasonStatsRepository extends JpaRepository<PlayerSeasonStats, Integer> {

    List<PlayerSeasonStats> findByClubLeagueOrderByClubNameAsc(String league);

    List<PlayerSeasonStats> findByPlayerId(Integer playerId);

    List<PlayerSeasonStats> findByClubId(Integer clubId);

    List<PlayerSeasonStats> findByPlayerPrimaryPosition(String primaryPosition, Sort sort);

    List<PlayerSeasonStats> findByPlayerNameContainingIgnoreCase(String name);

    List<PlayerSeasonStats> findByPlayerRole(String role);


    List<PlayerSeasonStats> findByPlayerRoleAndClubLeague(String role, String league);

    List<PlayerSeasonStats> findByPlayerAgeBetween(Integer minAge, Integer maxAge);

    List<PlayerSeasonStats> findByPlayerRoleAndClubLeagueAndPlayerAgeBetween(
            String role, String league, Integer minAge, Integer maxAge
    );

    List<PlayerSeasonStats> findByClubLeagueOrderByGoalsDesc(String league);

    List<PlayerSeasonStats> findByPlayerRoleOrderByAssistsDesc(String role);

    List<PlayerSeasonStats> findAllByOrderByGoalsDesc();

    List<PlayerSeasonStats> findAllByOrderByAssistsDesc();

    List<PlayerSeasonStats> findAllByOrderByXgDesc();

    List<PlayerSeasonStats> findByGoalsGreaterThan(Integer goals);

    List<PlayerSeasonStats> findByPlayerAgeLessThanOrderByGoalsDesc(Integer age);


    void deleteByPlayerId(Integer playerId);

    List<PlayerSeasonStats> findByPlayerPrimaryPositionAndClubLeague(String primaryPosition, String league, Sort sort);

    List<PlayerSeasonStats> findByPlayerNation(String nation);
}