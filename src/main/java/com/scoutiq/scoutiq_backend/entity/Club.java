package com.scoutiq.scoutiq_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "clubs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Club {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 150)
    private String league;

    @Column(name = "club_code")
    private String clubCode;

    // Link to all player stats in this club
    @OneToMany(mappedBy = "club", fetch = FetchType.LAZY)
    private List<PlayerSeasonStats> playerStats;
}