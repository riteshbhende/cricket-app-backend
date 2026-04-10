package com.Resume_Project.My_Cricket_Application.controller;

import com.Resume_Project.My_Cricket_Application.model.Score;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ScoreSocketController {

    @MessageMapping("/score")
    @SendTo("/topic/live-score")
    public Score broadcastScore(Score score) {
        return score;
    }
}