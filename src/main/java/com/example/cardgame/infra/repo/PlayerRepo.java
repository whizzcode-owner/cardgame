package com.example.cardgame.infra.repo;

import com.example.cardgame.core.domain.Player;
import com.example.cardgame.core.spi.IPlayerRepository;
import com.example.cardgame.infra.dao.PlayerDAO;
import com.example.cardgame.infra.mapper.PlayerMapper;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public record PlayerRepo(PlayerDAO playerDAO, PlayerMapper playerMapper) implements IPlayerRepository {

    @Override
    public void create(Player player) {
        var entity = playerMapper.toEntity(player);
        this.playerDAO.save(entity);
    }

    @Override
    public Optional<Player> findById(String playerId) {
        return this.playerDAO.findById(playerId).map(playerMapper::toDomain);
    }
}
