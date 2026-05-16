package com.scoutiq.scoutiq_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GoalkeeperCardDTO {

    // Player info
    private Integer id;
    private String name;
    private String nation;
    private Integer age;
    private String preferredFoot;

    // Club info
    private String clubName;
    private String league;

    // Key GK stats
    private Integer matches;
    private Integer minutes;
    private Integer saves;
    private Float savePercentage;
    private Integer cleanSheets;
    private Float cleanSheetPercentage;
    private Float goalsAgainstPer90;
}