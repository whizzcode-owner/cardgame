package com.example.cardgame.core.spi;

import com.example.cardgame.core.domain.Shoe;
import com.example.cardgame.core.domain.StandardCard;

import java.util.List;
import java.util.Optional;


public interface ICardRepository {

    void create(Shoe shoe);

    Optional<Shoe> findById(String shoeId);

    List<StandardCard> searchDeckCards();

}
