package com.example.cardgame.api.mapper;

import com.example.cardgame.api.dto.StandardCardDTO;
import com.example.cardgame.core.domain.StandardCard;
import org.springframework.stereotype.Component;

@Component("api_card_mapper")
public class CardMapper {

    public StandardCardDTO toDTO(StandardCard game) {
        return new StandardCardDTO(game.suite(), game.number());
    }
}
