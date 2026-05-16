package com.scoutiq.scoutiq_backend.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerCardDTO {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String nation;
    private Integer age;
    private String position;
    private String role;
    private String preferredFoot;

    // Club info
    private String clubName;
    private String league;

}