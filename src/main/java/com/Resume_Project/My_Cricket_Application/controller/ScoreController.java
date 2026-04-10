package com.Resume_Project.My_Cricket_Application.controller;

import com.Resume_Project.My_Cricket_Application.model.Score;
import com.Resume_Project.My_Cricket_Application.service.ScoreService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/scores")
public class ScoreController {

    private final ScoreService service;
    private final SimpMessagingTemplate messagingTemplate;

    public ScoreController(ScoreService service,
                           SimpMessagingTemplate messagingTemplate) {
        this.service = service;
        this.messagingTemplate = messagingTemplate;
    }

    @GetMapping
    public List<Score> getAll() {
        return service.getAllScores();
    }

    @GetMapping("/{matchId}")
    public List<Score> getByMatch(@PathVariable String matchId) {
        return service.getScoresByMatch(matchId);
    }

    @PostMapping
    public Score add(@RequestBody Score score) {
        Score saved = service.saveScore(score);

        // 🔥 MULTI-USER WEBSOCKET
        messagingTemplate.convertAndSend(
                "/topic/live-score/" + score.getMatchId(),
                saved
        );

        return saved;
    }

    @GetMapping("/test")
    public String test() {

        return "Backend working start";
    }
}