package com.scoutiq.scoutiq_backend.mapper;

import com.scoutiq.scoutiq_backend.dto.GoalkeeperCardDTO;
import com.scoutiq.scoutiq_backend.dto.GoalkeeperScoutDTO;
import com.scoutiq.scoutiq_backend.entity.GoalkeeperSeasonStats;

public class GoalkeeperMapper {

    public static GoalkeeperCardDTO toCardDTO(GoalkeeperSeasonStats stats) {
        return GoalkeeperCardDTO.builder()
                .id(stats.getPlayer().getId())
                .name(stats.getPlayer().getName())
                .nation(stats.getPlayer().getNation())
                .age(stats.getPlayer().getAge())
                .preferredFoot(stats.getPlayer().getPreferredFoot())
                .clubName(stats.getClub().getName())
                .league(stats.getClub().getLeague())
                .matches(stats.getMatches())
                .minutes(stats.getMinutes())
                .saves(stats.getSaves())
                .savePercentage(stats.getSavePercentage())
                .cleanSheets(stats.getCleanSheets())
                .cleanSheetPercentage(stats.getCleanSheetPercentage())
                .goalsAgainstPer90(stats.getGoalsAgainstPer90())
                .build();
    }

    public static GoalkeeperScoutDTO toScoutDTO(GoalkeeperSeasonStats stats) {
        return GoalkeeperScoutDTO.builder()
                // Player info
                .id(stats.getPlayer().getId())
                .name(stats.getPlayer().getName())
                .nation(stats.getPlayer().getNation())
                .age(stats.getPlayer().getAge())
                .position(stats.getPlayer().getPrimaryPosition())
                .preferredFoot(stats.getPlayer().getPreferredFoot())
                // Club info
                .clubName(stats.getClub().getName())
                .league(stats.getClub().getLeague())
                .clubCode(stats.getClub().getClubCode())
                // Match stats
                .matches(stats.getMatches())
                .starts(stats.getStarts())
                .minutes(stats.getMinutes())
                .nineties(stats.getNineties())
                // Goals conceded
                .goalsAgainst(stats.getGoalsAgainst())
                .goalsAgainstPer90(stats.getGoalsAgainstPer90())
                // Saves
                .shotsOnTargetAgainst(stats.getShotsOnTargetAgainst())
                .saves(stats.getSaves())
                .savePercentage(stats.getSavePercentage())
                .saveRate(stats.getSaveRate())
                // Results
                .wins(stats.getWins())
                .draws(stats.getDraws())
                .losses(stats.getLosses())
                // Clean sheets
                .cleanSheets(stats.getCleanSheets())
                .cleanSheetPercentage(stats.getCleanSheetPercentage())
                // Penalties
                .pkAttempted(stats.getPkAttempted())
                .pkAgainst(stats.getPkAgainst())
                .pkSaved(stats.getPkSaved())
                .pkMissed(stats.getPkMissed())
                // Advanced metrics
                .psxg(stats.getPsxg())
                .psxgPerSot(stats.getPsxgPerSot())
                .psxgPlusMinus(stats.getPsxgPlusMinus())
                .shotStoppingPlusMinus(stats.getShotStoppingPlusMinus())
                // Distribution
                .passesCompleted(stats.getPassesCompleted())
                .passesAttempted(stats.getPassesAttempted())
                .passCompletionPercentage(stats.getPassCompletionPercentage())
                .goalKicksAttempted(stats.getGoalKicksAttempted())
                .launchPercentage(stats.getLaunchPercentage())
                .avgGoalKickLength(stats.getAvgGoalKickLength())
                // Sweeping
                .crossesFaced(stats.getCrossesFaced())
                .crossesStopped(stats.getCrossesStopped())
                .crossStopPercentage(stats.getCrossStopPercentage())
                .opa(stats.getOpa())
                .opaPer90(stats.getOpaPer90())
                .avgDistance(stats.getAvgDistance())
                .build();
    }
}