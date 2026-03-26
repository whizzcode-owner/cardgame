package com.example.cardgame.infra.entity;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "STANDARD_CARDS")
public class StandardCardEntity {

    @EmbeddedId
    private StandardCardEntityId cardId;

    public StandardCardEntity() {
    }

    public StandardCardEntity(StandardCardEntityId cardId) {
        this.cardId = cardId;
    }

    public StandardCardEntityId getCardId() {
        return cardId;
    }

    public void setCardId(StandardCardEntityId cardId) {
        this.cardId = cardId;
    }
}