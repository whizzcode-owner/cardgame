package com.example.cardgame.core.spi;

import com.example.cardgame.core.domain.Player;

import java.util.Optional;


public interface IPlayerRepository {

    void create(Player player);

    Optional<Player> findById(String playerId);
}
