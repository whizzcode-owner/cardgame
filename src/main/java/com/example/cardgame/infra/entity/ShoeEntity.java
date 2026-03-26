package com.example.cardgame.infra.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "SHOES")
public class ShoeEntity {
    @Id
    @Column(name = "shoe_id")
    private String id;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<StandardCardEntity> cards;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<StandardCardEntity> dealtCards;

    public ShoeEntity() {
    }

    public ShoeEntity(String id, List<StandardCardEntity> cards, List<StandardCardEntity> dealtCards) {
        this.id = id;
        this.cards = cards;
        this.dealtCards = dealtCards;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<StandardCardEntity> getCards() {
        return cards;
    }

    public void setCards(List<StandardCardEntity> cards) {
        this.cards = cards;
    }

    public List<StandardCardEntity> getDealtCards() {
        return dealtCards;
    }

    public void setDealtCards(List<StandardCardEntity> dealtCards) {
        this.dealtCards = dealtCards;
    }
}
