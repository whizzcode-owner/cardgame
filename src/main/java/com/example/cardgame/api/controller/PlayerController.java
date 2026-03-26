package com.example.cardgame.api.controller;

import com.example.cardgame.api.dto.CreatePlayerDTO;
import com.example.cardgame.core.service.PlayerService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/players")
public record PlayerController(PlayerService playerService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createPlayer(@RequestBody CreatePlayerDTO dto) {
        return this.playerService.create(dto.username());
    }

}
