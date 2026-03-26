package com.example.cardgame.core.domain;

import java.util.List;

public class Player {
    public final String id;
    public final String username;
    private final List<StandardCard> cards;

    public Player(String id, String username, List<StandardCard> cards) {
        this.id = id;
        this.username = username;
        this.cards = cards;
    }

    public void addCards(List<StandardCard> cards) {
        this.cards.addAll(cards);
    }

    public List<StandardCard> getCards() {
        return cards;
    }

    public int getTotalCardValue() {
        return this.cards.stream().mapToInt(StandardCard::number).sum();
    }

    public String getUsername() {
        return username;
    }
}
