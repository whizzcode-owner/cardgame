package com.example.cardgame.api.mapper;

import com.example.cardgame.api.dto.ShoeDTO;
import com.example.cardgame.core.domain.Shoe;
import org.springframework.stereotype.Component;

@Component("api_shoe_mapper")
public record ShoeMapper(CardMapper cardMapper) {

    public ShoeDTO toDTO(Shoe shoe) {
        var cardDTOs = shoe.getCards().stream().map(cardMapper::toDTO).toList();
        return new ShoeDTO(shoe.id, cardDTOs);
    }
}
