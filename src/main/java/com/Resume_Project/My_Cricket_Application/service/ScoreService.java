package com.Resume_Project.My_Cricket_Application.service;

import com.Resume_Project.My_Cricket_Application.model.Score;
import com.Resume_Project.My_Cricket_Application.repository.ScoreRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ScoreService {

    private final ScoreRepository repository;

    public ScoreService(ScoreRepository repository) {
        this.repository = repository;
    }

    public Score saveScore(Score score) {
        score.setTime(LocalDateTime.now());
        return repository.save(score);
    }

    public List<Score> getAllScores() {
        return repository.findAll();
    }

    public List<Score> getScoresByMatch(String matchId) {
        return repository.findByMatchId(matchId);
    }
}