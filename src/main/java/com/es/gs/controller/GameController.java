package com.es.gs.controller;

import com.es.gs.model.Direction;
import com.es.gs.model.GameState;
import com.es.gs.service.SnakeGameService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private final SnakeGameService gameService;

    public GameController(SnakeGameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/new")
    public GameState newGame() {
        return gameService.newGame();
    }

    @PostMapping("/tick")
    public GameState tick(@RequestBody Map<String, String> body) {
        String dirStr = body.get("direction");
        Direction dir = dirStr != null ? Direction.valueOf(dirStr.toUpperCase()) : null;
        return gameService.tick(dir);
    }
}
