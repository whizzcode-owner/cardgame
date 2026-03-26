package com.example.cardgame.api.mapper;

import com.example.cardgame.api.dto.GameDTO;
import com.example.cardgame.core.domain.Game;
import org.springframework.stereotype.Component;

@Component("api_game_mapper")
public record GameMapper(ShoeMapper shoeMapper, PlayerMapper playerMapper) {

    public GameDTO toDTO(Game game) {
        var shoeDTO = game.getShoe().map(shoeMapper::toDTO).orElse(null);
        var playerDTOs = game.getPlayers().stream().map(playerMapper::toDTO).toList();
        return new GameDTO(game.id, playerDTOs, shoeDTO);
    }
}
