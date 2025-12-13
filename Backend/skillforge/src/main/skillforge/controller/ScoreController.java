package com.example.skillforge.Controller;

import com.example.skillforge.Model.Score;
import com.example.skillforge.Services.ScoresService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scores")
@CrossOrigin(origins = "*")
public class ScoreController {

    @Autowired
    private ScoresService scoresService;

    @PostMapping
    public Score saveScore(@RequestBody Score score) {
        return scoresService.saveScore(score);
    }

    @GetMapping("/user/{userId}")
    public List<Score> getScoresByUser(@PathVariable Long userId) {
        return scoresService.getScoresByUser(userId);
    }
}
