package com.example.cardgame.infra.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "PLAYERS")
public class PlayerEntity {
    @Id
    @Column(name = "player_id")
    private String id;
    @Column
    private String username;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<StandardCardEntity> cards;

    public PlayerEntity() {
    }

    public PlayerEntity(String id, String username, List<StandardCardEntity> cards) {
        this.id = id;
        this.username = username;
        this.cards = cards;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}