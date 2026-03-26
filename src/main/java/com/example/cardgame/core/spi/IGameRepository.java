package com.example.cardgame.core.spi;

import com.example.cardgame.core.domain.Game;

import java.util.Optional;

public interface IGameRepository {

    Optional<Game> findById(String gameId);

    void create(Game game);

    void saveGame(Game game);

    void delete(String gameId);
}
