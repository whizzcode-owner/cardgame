package com.example.cardgame.core.service;

import com.example.cardgame.core.domain.Game;
import com.example.cardgame.core.domain.Player;
import com.example.cardgame.core.domain.Shoe;
import com.example.cardgame.core.domain.StandardCard;
import com.example.cardgame.core.exception.GameNotFoundException;
import com.example.cardgame.core.exception.PlayerNotFoundException;
import com.example.cardgame.core.exception.ShoeNotFoundException;
import com.example.cardgame.core.spi.IGameRepository;
import com.example.cardgame.core.spi.IPlayerRepository;
import com.example.cardgame.core.spi.ICardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GameService {
    private final IGameRepository gameRepo;
    private final ICardRepository shoeRepo;
    private final IPlayerRepository playerRepo;

    public GameService(final IGameRepository gameRepo, final ICardRepository shoeRepo, final IPlayerRepository playerRepo) {
        this.gameRepo = gameRepo;
        this.shoeRepo = shoeRepo;
        this.playerRepo = playerRepo;
    }

    public String create(final String name) {
        var id = UUID.randomUUID().toString();
        var game = new Game(id, List.of(), null);
        this.gameRepo.create(game);
        return game.id;
    }

    public Optional<Game> findById(final String gameId) {
        return this.gameRepo.findById(gameId);
    }

    public void addShoe(final String gameId, final String shoeId) {
        var game = this.gameRepo.findById(gameId).orElseThrow(GameNotFoundException::new);
        var shoe = this.shoeRepo.findById(shoeId).orElseThrow(ShoeNotFoundException::new);
        if (game.getShoe().isPresent()) throw new RuntimeException("Shoe already exists");
        game.setShoe(shoe);
        this.gameRepo.saveGame(game);
    }

    public void shuffleShoe(final String gameId) {
        var game = this.gameRepo.findById(gameId).orElseThrow(GameNotFoundException::new);
        game.getShoe().ifPresentOrElse(
                Shoe::shuffle,
                () -> {
                    throw new RuntimeException("Shoe doesn't exist");
                }
        );
        this.gameRepo.saveGame(game);
    }

    public List<StandardCard> dealCards(final String gameId, final String playerId, int numberOfCards) {
        var game = this.gameRepo.findById(gameId).orElseThrow(GameNotFoundException::new);
        var player = game.findPlayer(playerId).orElseThrow(PlayerNotFoundException::new);
        var cards = game.getShoe().orElseThrow(ShoeNotFoundException::new).draw(numberOfCards);
        player.addCards(cards);
        this.gameRepo.saveGame(game);
        return cards;
    }

    public void delete(final String gameId) {
        this.gameRepo.delete(gameId);
    }

    public void addPlayer(final String gameId, final String playerId) {
        var game = this.gameRepo.findById(gameId).orElseThrow(GameNotFoundException::new);
        var player = this.playerRepo.findById(playerId).orElseThrow(PlayerNotFoundException::new);
        game.addPlayer(player);
        this.gameRepo.saveGame(game);
    }

    public void removePlayer(final String gameId, final String playerId) {
        var game = this.gameRepo.findById(gameId).orElseThrow(GameNotFoundException::new);
        game.removePlayer(playerId);
        this.gameRepo.saveGame(game);
    }

    public Optional<Player> findPlayer(final String gameId, final String playerId) {
        return this.gameRepo.findById(gameId)
                .orElseThrow(GameNotFoundException::new)
                .findPlayer(playerId);
    }

    public List<Player> searchPlayers(final String gameId) {
        return this.gameRepo.findById(gameId)
                .orElseThrow(GameNotFoundException::new)
                .getPlayers();
    }
}
