package com.example.cardgame.api.controller;

import com.example.cardgame.api.dto.CreateGameDTO;
import com.example.cardgame.api.dto.GameDTO;
import com.example.cardgame.api.dto.PlayerDTO;
import com.example.cardgame.api.dto.StandardCardDTO;
import com.example.cardgame.api.exception.ResourceNotFoundException;
import com.example.cardgame.api.mapper.CardMapper;
import com.example.cardgame.api.mapper.GameMapper;
import com.example.cardgame.api.mapper.PlayerMapper;
import com.example.cardgame.core.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/games")
public record GameController(GameService gameService, GameMapper gameMapper, CardMapper cardMapper,
                             PlayerMapper playerMapper) {

    @GetMapping("/{gameId}")
    public GameDTO getGame(@PathVariable String gameId) {
        return this.gameService.findById(gameId)
                .map(this.gameMapper::toDTO)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createGame(@RequestBody CreateGameDTO dto) {
        return this.gameService.create(dto.name());
    }

    @DeleteMapping("/{gameId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteGame(@PathVariable String gameId) {
        this.gameService.delete(gameId);
    }

    @PostMapping("/{gameId}/shoes/{shoeId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addShoe(@PathVariable String gameId, @PathVariable String shoeId) {
        this.gameService.addShoe(gameId, shoeId);
    }

    @PostMapping("/{gameId}/suffle-shoe")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void shuffleShoe(@PathVariable String gameId) {
        this.gameService.shuffleShoe(gameId);
    }

    @GetMapping("/{gameId}/players/{playerId}/deal-cards")
    public List<StandardCardDTO> dealCards(@PathVariable String gameId, @PathVariable String playerId) {
        return this.gameService.dealCards(gameId, playerId, 1)
                .stream()
                .map(this.cardMapper::toDTO)
                .toList();
    }

    @PostMapping("/{gameId}/players/{playerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addPlayer(@PathVariable String gameId, @PathVariable String playerId) {
        this.gameService.addPlayer(gameId, playerId);
    }

    @DeleteMapping("/{gameId}/players/{playerId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removePlayer(@PathVariable String gameId, @PathVariable String playerId) {
        this.gameService.removePlayer(gameId, playerId);
    }

    @GetMapping("/{gameId}/players/{playerId}")
    public PlayerDTO getPlayer(@PathVariable String gameId, @PathVariable String playerId) {
        return this.gameService.findPlayer(gameId, playerId)
                .map(this.playerMapper::toDTO)
                .orElseThrow(ResourceNotFoundException::new);
    }

    @GetMapping("/{gameId}/players")
    public List<PlayerDTO> searchPlayers(@PathVariable String gameId) {
        return this.gameService.searchPlayers(gameId)
                .stream()
                .map(this.playerMapper::toDTO)
                .toList();
    }

}
