package com.scoutiq.scoutiq_backend.repository;

import com.scoutiq.scoutiq_backend.entity.Club;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClubRepository extends JpaRepository<Club, Integer> {

    List<Club> findByLeague(String league);

}