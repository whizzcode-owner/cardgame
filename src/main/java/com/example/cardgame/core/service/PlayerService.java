package com.example.cardgame.core.service;

import com.example.cardgame.core.domain.Player;
import com.example.cardgame.core.spi.IPlayerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PlayerService {
    private final IPlayerRepository playerRepository;

    public PlayerService(final IPlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    public String create(String username) {
        var id = UUID.randomUUID().toString();
        var player = new Player(id, username, List.of());
        this.playerRepository.create(player);
        return player.id;
    }
}
