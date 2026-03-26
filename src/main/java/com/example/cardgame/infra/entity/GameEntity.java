package com.example.cardgame.infra.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "GAMES")
public class GameEntity {
    @Id
    public String id;
    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    public List<PlayerEntity> players;
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name = "shoe_id")
    public ShoeEntity shoe;

    public GameEntity() {
    }

    public GameEntity(String id, List<PlayerEntity> players, ShoeEntity shoe) {
        this.id = id;
        this.players = players;
        this.shoe = shoe;
    }


}