package com.scoutiq.scoutiq_backend.mapper;

import com.scoutiq.scoutiq_backend.dto.PlayerCardDTO;
import com.scoutiq.scoutiq_backend.dto.PlayerScoutDTO;
import com.scoutiq.scoutiq_backend.entity.PlayerSeasonStats;

public class PlayerMapper {


    public static PlayerScoutDTO toScoutDTO(PlayerSeasonStats stats) {
        return PlayerScoutDTO.builder()

                // player data
                .id(stats.getPlayer().getId())
                .name(stats.getPlayer().getName())
                .nation(stats.getPlayer().getNation())
                .age(stats.getPlayer().getAge())
                .primaryPosition(stats.getPlayer().getPosition())
                .position(stats.getPlayer().getPosition())
                .preferredFoot(stats.getPlayer().getPreferredFoot())
                .role(stats.getPlayer().getRole())

                // club & basic data
                .clubName(stats.getClub().getName())
                .league(stats.getClub().getLeague())
                .minutes(stats.getMinutes())
                .matches(stats.getMatches())
                .yellowCards(stats.getYellowCards())
                .redCards(stats.getRedCards())

                // Goal Involvement
                .goals(stats.getGoals())
                .assists(stats.getAssists())
                .gA(stats.getGA())
                .goalsPer90(stats.getGoalsPer90())
                .assistsPer90(stats.getAssistsPer90())
                .xg(stats.getXg())
                .xag(stats.getXag())
                .npxg(stats.getNpxg())

                // Shooting
                .shots(stats.getShots())
                .shotsOnTarget(stats.getShotsOnTarget())
                .sotPercentage(stats.getSotPercentage())
                .shotsPer90(stats.getShotsPer90())
                .sotPer90(stats.getSotPer90())

                // Passing
                .passesAttempted(stats.getPassesAttempted())
                .completedPasses(stats.getCompletedPasses())
                .passComplPerce(stats.getPassComplPerce())
                .keyPasses(stats.getKeyPasses())
                .progressivePasses(stats.getProgressivePasses())

                // Dribbling &
                .dribbles(stats.getDribbles())
                .dribblesCompleted(stats.getDribblesCompleted())
                .touches(stats.getTouches())
                .defThirdTouches(stats.getDefThirdTouches())
                .midThirdTouches(stats.getMidThirdTouches())
                .attThirdTouches(stats.getAttThirdTouches())
                .carries(stats.getCarries())
                .progressiveCarries(stats.getProgressiveCarries())
                .progressiveRuns(stats.getProgressiveRuns())
                .carryDistance(stats.getCarryDistance())
                .progCarryDistance(stats.getProgCarryDistance())
                .progCarriesPerce(stats.getProgCarriesPerce())

                // Defending
                .tackles(stats.getTackles())
                .tklWon(stats.getTklWon())
                .tklPerce(stats.getTklPerce())
                .interceptions(stats.getInterceptions())
                .blocks(stats.getBlocks())
                .clr(stats.getClr())
                .aerialsWon(stats.getAerialsWon())

                // Chance Creation
                .sca(stats.getSca())
                .sca90(stats.getSca90())
                .gca(stats.getGca())
                .gca90(stats.getGca90())

                .build();
    }

    public static PlayerCardDTO toCardDTO(PlayerSeasonStats stats) {
        return PlayerCardDTO.builder()
                .id(stats.getPlayer().getId())
                .name(stats.getPlayer().getName())
                .nation(stats.getPlayer().getNation())
                .age(stats.getPlayer().getAge())
                .position(stats.getPlayer().getPrimaryPosition())
                .role(stats.getPlayer().getRole())
                .preferredFoot(stats.getPlayer().getPreferredFoot())
                .clubName(stats.getClub().getName())
                .league(stats.getClub().getLeague())
                .build();
    }
}