package com.example.cardgame.infra.mapper;

import com.example.cardgame.core.domain.Game;
import com.example.cardgame.infra.entity.GameEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Optional;

import static java.util.stream.Collectors.toCollection;

@Component
public record GameMapper(CardMapper cardMapper, PlayerMapper playerMapper) {

    public Game toDomain(GameEntity entity) {
        var shoe = Optional.ofNullable(entity.shoe).map(this.cardMapper::toDomain).orElse(null);
        var players = entity.players.stream().map(this.playerMapper::toDomain).collect(toCollection(ArrayList::new));
        return new Game(entity.id, players, shoe);
    }

    public GameEntity toEntity(Game domain) {
        var shoe = domain.getShoe().map(this.cardMapper::toEntity).orElse(null);
        var players = domain.getPlayers().stream().map(this.playerMapper::toEntity).collect(toCollection(ArrayList::new));
        return new GameEntity(domain.id, players, shoe);
    }
}
