package com.Resume_Project.My_Cricket_Application.repository;

import com.Resume_Project.My_Cricket_Application.model.Score;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScoreRepository extends JpaRepository<Score, Long> {
    List<Score> findByMatchId(String matchId);
}