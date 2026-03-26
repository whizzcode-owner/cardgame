package com.example.cardgame.api.mapper;

import com.example.cardgame.api.dto.PlayerDTO;
import com.example.cardgame.core.domain.Player;
import org.springframework.stereotype.Component;


@Component("api_player_mapper")
public record PlayerMapper(CardMapper cardMapper) {

    public PlayerDTO toDTO(Player domain) {
        var cardDTOs = domain.getCards().stream().map(this.cardMapper::toDTO).toList();
        return new PlayerDTO(
                domain.id,
                domain.username,
                cardDTOs,
                domain.getTotalCardValue()
        );
    }
}
