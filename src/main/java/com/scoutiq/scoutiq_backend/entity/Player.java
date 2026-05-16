package com.scoutiq.scoutiq_backend.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "players")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private String nation;
    private Integer age;

    @Column(name = "primary_position")
    private String primaryPosition;

    @Column(name = "position", length = 150)
    private String position;

    @Column(name = "preferred_foot", length = 150)
    private String preferredFoot;

    @Column(name = "role", length = 100)
    private String role;

    // Link to season stats
    @OneToMany(mappedBy = "player", fetch = FetchType.LAZY)
    private List<PlayerSeasonStats> seasonStats;

    // Link to goalkeeper stats
    @OneToMany(mappedBy = "player", fetch = FetchType.LAZY)
    private List<GoalkeeperSeasonStats> goalkeeperStats;
}