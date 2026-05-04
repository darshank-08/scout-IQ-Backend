package com.scoutiq.scoutiq_backend.controller;

import com.scoutiq.scoutiq_backend.entity.Club;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
public class ClubController {

    @Autowired
    private ClubService clubService;

    @GetMapping("/league/{league}")
    public List<Club> getByLeague(@PathVariable String league) {
        return clubService.getByLeague(league);
    }

}