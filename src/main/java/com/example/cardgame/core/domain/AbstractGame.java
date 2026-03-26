package com.example.cardgame.core.domain;

import java.util.List;
import java.util.Optional;

public abstract class AbstractGame {
    public final String id;
    protected List<Player> players;
    protected Shoe shoe;


    protected AbstractGame(String id, List<Player> players, Shoe shoe) {
        this.id = id;
        this.players = players;
        this.shoe = shoe;
    }

    public Optional<Player> findPlayer(String playerId) {
        return this.players.stream()
                .filter(player -> player.id.equals(playerId))
                .findFirst();
    }

    public void addPlayer(Player player) {
        this.findPlayer(player.id).ifPresentOrElse(
                (_) -> {
                    throw new RuntimeException("Player already exists");
                },
                () -> {
                    this.players.add(player);
                }
        );
    }

    public void removePlayer(String playerId) {
        this.players.removeIf(player -> player.id.equals(playerId));
    }

    public Optional<Shoe> getShoe() {
        return Optional.ofNullable(shoe);
    }

    public void setShoe(Shoe shoe) {
        this.shoe = shoe;
    }

    public List<Player> getPlayers() {
        return players;
    }


}
