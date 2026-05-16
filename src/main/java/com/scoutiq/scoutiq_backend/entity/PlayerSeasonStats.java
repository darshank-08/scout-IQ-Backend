package com.scoutiq.scoutiq_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player_season_stats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerSeasonStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relationship to Player
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false)
    private Player player;

    // Relationship to Club
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id", nullable = false)
    private Club club;

    @Column(name = "season_id")
    private Integer seasonId;

    private Integer minutes;
    private Integer matches;
    private Integer goals;
    private Integer assists;
    private Float xg;
    private Integer shots;

    @Column(name = "shots_on_target")
    private Integer shotsOnTarget;

    private Integer dribbles;

    @Column(name = "dribbles_completed")
    private Integer dribblesCompleted;

    private Integer tackles;
    private Integer interceptions;
    private Integer blocks;

    @Column(name = "aerials_won")
    private Integer aerialsWon;

    @Column(name = "progressive_passes")
    private Integer progressivePasses;

    @Column(name = "progressive_carries")
    private Integer progressiveCarries;

    private Integer touches;

    @Column(name = "passes_attempted")
    private Integer passesAttempted;

    @Column(name = "key_passes")
    private Integer keyPasses;

    private Float xag;
    private Float npxg;

    @Column(name = "progressive_runs")
    private Integer progressiveRuns;

    @Column(name = "yellow_cards")
    private Integer yellowCards;

    @Column(name = "red_cards")
    private Integer redCards;

    private Float nineties;

    @Column(name = "g_a")
    private Integer gA;

    @Column(name = "sot_percentage")
    private Float sotPercentage;

    @Column(name = "shots_per_90")
    private Float shotsPer90;

    @Column(name = "sot_per_90")
    private Float sotPer90;

    @Column(name = "completed_passes")
    private Integer completedPasses;

    @Column(name = "pass_compl_perce")
    private Float passComplPerce;

    private Integer sca;

    @Column(name = "sca_90")
    private Float sca90;

    private Integer gca;

    @Column(name = "gca_90")
    private Float gca90;

    @Column(name = "tkl_won")
    private Integer tklWon;

    @Column(name = "tkl_perce")
    private Float tklPerce;

    private Integer clr;

    @Column(name = "def_third_touches")
    private Integer defThirdTouches;

    @Column(name = "mid_third_touches")
    private Integer midThirdTouches;

    @Column(name = "att_third_touches")
    private Integer attThirdTouches;

    @Column(name = "carry_distance")
    private Float carryDistance;

    @Column(name = "prog_carry_distance")
    private Float progCarryDistance;

    private Integer carries;

    @Column(name = "prog_carries_perce")
    private Float progCarriesPerce;

    @Column(name = "assists_per_90")
    private Float assistsPer90;

    @Column(name = "goals_per_90")
    private Float goalsPer90;
}