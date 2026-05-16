package com.scoutiq.scoutiq_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "goalkeeper_season_stats")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoalkeeperSeasonStats {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "club_id")
    private Club club;

    @Column(name = "season_id")
    private Integer seasonId;

    private Integer matches;
    private Integer starts;
    private Integer minutes;
    private Float nineties;

    @Column(name = "goals_against")
    private Integer goalsAgainst;

    @Column(name = "goals_against_per_90")
    private Float goalsAgainstPer90;

    @Column(name = "shots_on_target_against")
    private Integer shotsOnTargetAgainst;

    private Integer saves;

    @Column(name = "save_percentage")
    private Float savePercentage;

    private Integer wins;
    private Integer draws;
    private Integer losses;

    @Column(name = "clean_sheets")
    private Integer cleanSheets;

    @Column(name = "clean_sheet_percentage")
    private Float cleanSheetPercentage;

    @Column(name = "pk_attempted")
    private Integer pkAttempted;

    @Column(name = "pk_against")
    private Integer pkAgainst;

    @Column(name = "pk_saved")
    private Integer pkSaved;

    @Column(name = "pk_missed")
    private Integer pkMissed;

    private Float psxg;

    @Column(name = "psxg_per_sot")
    private Float psxgPerSot;

    @Column(name = "psxg_plus_minus")
    private Float psxgPlusMinus;

    @Column(name = "passes_completed")
    private Integer passesCompleted;

    @Column(name = "passes_attempted")
    private Integer passesAttempted;

    @Column(name = "pass_completion_percentage")
    private Float passCompletionPercentage;

    @Column(name = "goal_kicks_attempted")
    private Integer goalKicksAttempted;

    @Column(name = "launch_percentage")
    private Float launchPercentage;

    @Column(name = "avg_goal_kick_length")
    private Float avgGoalKickLength;

    @Column(name = "crosses_faced")
    private Integer crossesFaced;

    @Column(name = "crosses_stopped")
    private Integer crossesStopped;

    @Column(name = "cross_stop_percentage")
    private Float crossStopPercentage;

    private Integer opa;

    @Column(name = "opa_per_90")
    private Float opaPer90;

    @Column(name = "avg_distance")
    private Float avgDistance;

    @Column(name = "save_rate")
    private Double saveRate;

    @Column(name = "shot_stopping_plus_minus")
    private Double shotStoppingPlusMinus;
}