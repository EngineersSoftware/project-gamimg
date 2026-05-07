package com.devseniorcode.andresh.project_gamimg.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.devseniorcode.andresh.project_gamimg.entity.Gamer;

public interface GamerRepository extends JpaRepository<Gamer, Long> {

    Optional<Gamer> findByNickname(String nickname); // Query Method
    // SELECT * FROM gamers WHERE nickname = ?
    List<Gamer> findByCountryContaining(String country); // Query Method
    // SELECT * FROM gamers WHERE country LIKE %?%
    List<Gamer> findByRankingGreaterThan(Integer ranking); // Query Method
    // SELECT * FROM gamers WHERE ranking > ?
    List<Gamer> findByCountryAndRankingLessThan(String country, Integer ranking);

    @Query("SELECT g FROM Gamer g WHERE g.ranking BETWEEN :min AND :max ORDER BY g.ranking ASC")
    List<Gamer> findByRankingBetween(@Param("min") Integer min, @Param("max") Integer max); // Query Method
    // SELECT * FROM gamers WHERE ranking BETWEEN ? AND ? ORDER BY ranking ASC

    @Query("SELECT g FROM Gamer g JOIN g.teams t WHERE t.id = :teamId")
    List<Gamer> findGamersByTeamId(@Param("teamId") Long teamId); // Query Method
    // SELECT * FROM gamers JOIN teams ON gamers.team_id = teams.id WHERE teams.id = ?

    @Query("SELECT g FROM Gamer g WHERE SIZE(g.teams) > :minTeams")
    List<Gamer> findGamersWithMultipleTeams(@Param("minTeams") Integer minTeams); // Query Method
}
