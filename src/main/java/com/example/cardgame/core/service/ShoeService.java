package com.example.cardgame.core.service;

import com.example.cardgame.core.domain.Shoe;
import com.example.cardgame.core.spi.ICardRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.stream.IntStream;

@Service
public class ShoeService {
    private final ICardRepository shoeRepository;

    public ShoeService(final ICardRepository shoeRepository) {
        this.shoeRepository = shoeRepository;
    }

    public String create(int numberOfDecks) {
        var deck = this.shoeRepository.searchDeckCards();

        var id = UUID.randomUUID().toString();
        var cards = IntStream.range(0, numberOfDecks)
                .mapToObj(_ -> List.copyOf(deck))
                .flatMap(Collection::stream)
                .toList();
        var shoe = new Shoe(id, cards, List.of());
        this.shoeRepository.create(shoe);
        return shoe.id;
    }
}
