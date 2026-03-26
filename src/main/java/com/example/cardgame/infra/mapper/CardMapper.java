package com.example.cardgame.infra.mapper;

import com.example.cardgame.core.domain.Shoe;
import com.example.cardgame.core.domain.StandardCard;
import com.example.cardgame.infra.entity.ShoeEntity;
import com.example.cardgame.infra.entity.StandardCardEntity;
import com.example.cardgame.infra.entity.StandardCardEntityId;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static java.util.stream.Collectors.toCollection;

@Component
public class CardMapper {

    public Shoe toDomain(ShoeEntity entity) {
        var cards = entity.getCards().stream().map(this::toDomain).collect(toCollection(ArrayList::new));
        var dealtCards = entity.getDealtCards().stream().map(this::toDomain).collect(toCollection(ArrayList::new));
        return new Shoe(entity.getId(), cards, dealtCards);
    }

    public ShoeEntity toEntity(Shoe domain) {
        var cards = domain.getCards().stream().map(this::toEntity).collect(toCollection(ArrayList::new));
        var dealtCards = domain.getDealtCards().stream().map(this::toEntity).collect(toCollection(ArrayList::new));
        return new ShoeEntity(domain.id, cards, dealtCards);
    }


    public StandardCard toDomain(StandardCardEntity entity) {
        var cardId = entity.getCardId();
        return new StandardCard(cardId.getSuite(), cardId.getNumber());
    }

    public StandardCardEntity toEntity(StandardCard domain) {
        var cardId = new StandardCardEntityId(domain.suite(), domain.number());
        return new StandardCardEntity(cardId);
    }
}
