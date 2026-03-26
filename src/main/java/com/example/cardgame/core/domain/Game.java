package com.example.cardgame.core.domain;

import java.util.List;

public class Game extends AbstractGame {

    public Game(String id, List<Player> players, Shoe shoe) {
        super(id, players, shoe);
    }
}
