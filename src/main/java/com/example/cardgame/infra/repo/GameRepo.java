package com.example.cardgame.infra.repo;

import com.example.cardgame.core.domain.Game;
import com.example.cardgame.core.spi.IGameRepository;
import com.example.cardgame.infra.dao.GameDAO;
import com.example.cardgame.infra.mapper.GameMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public record GameRepo(GameDAO gameDAO, GameMapper gameMapper) implements IGameRepository {

    @Override
    public Optional<Game> findById(String gameId) {
        return this.gameDAO.findById(gameId)
                .map(this.gameMapper::toDomain);
    }

    @Override
    public void create(Game game) {
        var entity = this.gameMapper.toEntity(game);
        this.gameDAO.save(entity);
    }

    @Override
    public void saveGame(Game game) {
        var entity = this.gameMapper.toEntity(game);
        this.gameDAO.save(entity);
    }

    @Override
    public void delete(String gameId) {
        this.gameDAO.deleteById(gameId);
    }
}
