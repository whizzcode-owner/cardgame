package com.example.cardgame.infra.repo;

import com.example.cardgame.core.domain.Shoe;
import com.example.cardgame.core.domain.StandardCard;
import com.example.cardgame.core.spi.ICardRepository;
import com.example.cardgame.infra.dao.ShoeDAO;
import com.example.cardgame.infra.dao.StandardCardDAO;
import com.example.cardgame.infra.mapper.CardMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public record CardRepo(
        ShoeDAO shoeDAO,
        StandardCardDAO standardCardDAO,
        CardMapper mapper
) implements ICardRepository {

    @Override
    public void create(Shoe shoe) {
        var entity = mapper.toEntity(shoe);
        this.shoeDAO.save(entity);
    }

    @Override
    public Optional<Shoe> findById(String shoeId) {
        return this.shoeDAO.findById(shoeId).map(mapper::toDomain);
    }

    @Override
    public List<StandardCard> searchDeckCards() {
        return this.standardCardDAO.findAll(Sort.by("cardId.suite").ascending().and(Sort.by("cardId.number").ascending()))
                .stream().map(mapper::toDomain)
                .toList();
    }
}
