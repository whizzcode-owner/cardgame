package com.example.cardgame.core.domain;

import java.util.List;

public class Shoe {
    public final String id;
    private List<StandardCard> cards;
    private List<StandardCard> dealtCards;

    public Shoe(final String id, final List<StandardCard> cards, final List<StandardCard> dealtCards) {
        this.id = id;
        this.cards = cards;
        this.dealtCards = dealtCards;
    }

    public List<StandardCard> draw(int numberOfCards) {
        var drawnCards = this.cards.stream().limit(numberOfCards).toList();
        this.cards.removeAll(drawnCards);
        this.dealtCards.addAll(drawnCards);
        return drawnCards;
    }

    public void shuffle() {
//        this.cards.;
    }

    public List<StandardCard> getCards() {
        return cards;
    }

    public void setCards(List<StandardCard> cards) {
        this.cards = cards;
    }

    public List<StandardCard> getDealtCards() {
        return dealtCards;
    }

    public void setDealtCards(List<StandardCard> dealtCards) {
        this.dealtCards = dealtCards;
    }
}
