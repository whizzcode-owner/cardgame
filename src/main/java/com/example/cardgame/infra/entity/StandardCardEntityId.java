package com.example.cardgame.infra.entity;

import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class StandardCardEntityId implements Serializable {
    private String suite;
    private int number;

    public StandardCardEntityId() {
    }

    public StandardCardEntityId(String suite, int number) {
        this.suite = suite;
        this.number = number;
    }

    public String getSuite() {
        return suite;
    }

    public void setSuite(String suite) {
        this.suite = suite;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }
}