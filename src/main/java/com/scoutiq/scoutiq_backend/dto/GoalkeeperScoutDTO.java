package com.scoutiq.scoutiq_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoalkeeperScoutDTO {

    // Player info
    private Integer id;
    private String name;
    private String nation;
    private Integer age;
    private String position;
    private String preferredFoot;

    // Club info
    private String clubName;
    private String league;
    private String clubCode;

    // Match stats
    private Integer matches;
    private Integer starts;
    private Integer minutes;
    private Float nineties;

    // Goals conceded
    private Integer goalsAgainst;
    private Float goalsAgainstPer90;

    // Saves
    private Integer shotsOnTargetAgainst;
    private Integer saves;
    private Float savePercentage;
    private Double saveRate;

    // Results
    private Integer wins;
    private Integer draws;
    private Integer losses;

    // Clean sheets
    private Integer cleanSheets;
    private Float cleanSheetPercentage;

    // Penalties
    private Integer pkAttempted;
    private Integer pkAgainst;
    private Integer pkSaved;
    private Integer pkMissed;

    // Advanced metrics
    private Float psxg;
    private Float psxgPerSot;
    private Float psxgPlusMinus;
    private Double shotStoppingPlusMinus;

    // Distribution
    private Integer passesCompleted;
    private Integer passesAttempted;
    private Float passCompletionPercentage;
    private Integer goalKicksAttempted;
    private Float launchPercentage;
    private Float avgGoalKickLength;

    // Sweeping
    private Integer crossesFaced;
    private Integer crossesStopped;
    private Float crossStopPercentage;
    private Integer opa;
    private Float opaPer90;
    private Float avgDistance;
}