package com.scoutiq.scoutiq_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerScoutDTO {
    private static final long serialVersionUID = 1L;

    // ========== From players table ==========
    private Integer id;
    private String name;
    private String nation;
    private Integer age;
    private String primaryPosition;
    private String position;
    private String preferredFoot;
    private String role;

    // ========== From clubs table ==========
    private String clubName;
    private String league;
    private String clubCode;

    // ========== From player_season_stats table ==========

    // --- Basic Info ---
    private Integer playerId;
    private Integer clubId;
    private Integer seasonId;
    private Integer minutes;
    private Integer matches;
    private Float nineties;  // 90s played

    // --- Goals & Assists ---
    private Integer goals;
    private Integer assists;
    private Integer gA;  // goals + assists combined
    private Float goalsPer90;
    private Float assistsPer90;

    // --- Expected Stats ---
    private Float xg;
    private Float xag;
    private Float npxg;  // non-penalty xG

    // --- Shooting ---
    private Integer shots;
    private Integer shotsOnTarget;
    private Float sotPercentage;  // shots on target %
    private Float shotsPer90;
    private Float sotPer90;  // shots on target per 90

    // --- Passing ---
    private Integer passesAttempted;
    private Integer completedPasses;
    private Float passComplPerce;  // pass completion %
    private Integer keyPasses;
    private Integer progressivePasses;

    // --- Dribbling & Carries ---
    private Integer dribbles;
    private Integer dribblesCompleted;
    private Integer touches;
    private Integer defThirdTouches;
    private Integer midThirdTouches;
    private Integer attThirdTouches;
    private Integer carries;
    private Integer progressiveCarries;
    private Integer progressiveRuns;
    private Float carryDistance;
    private Float progCarryDistance;
    private Float progCarriesPerce;  // progressive carries %

    // --- Defending ---
    private Integer tackles;
    private Integer tklWon;  // tackles won
    private Float tklPerce;  // tackle success %
    private Integer interceptions;
    private Integer blocks;
    private Integer clr;  // clearances

    // --- Aerial ---
    private Integer aerialsWon;

    // --- Chance Creation ---
    private Integer sca;  // shot-creating actions
    private Float sca90;  // SCA per 90
    private Integer gca;  // goal-creating actions
    private Float gca90;  // GCA per 90

    // --- Discipline ---
    private Integer yellowCards;
    private Integer redCards;
}