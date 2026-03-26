package com.example.cardgame.infra.mapper;

import com.example.cardgame.core.domain.Player;
import com.example.cardgame.infra.entity.PlayerEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

import static java.util.stream.Collectors.toCollection;

@Component
public record PlayerMapper(CardMapper cardMapper) {

    public Player toDomain(PlayerEntity entity) {
        var domainCards = entity.getCards().stream().map(this.cardMapper::toDomain).collect(toCollection(ArrayList::new));
        return new Player(entity.getId(), entity.getUsername(), domainCards);
    }

    public PlayerEntity toEntity(Player domain) {
        var entityCards = domain.getCards().stream().map(this.cardMapper::toEntity).collect(toCollection(ArrayList::new));
        return new PlayerEntity(domain.id, domain.username, entityCards);
    }

}
