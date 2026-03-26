package com.example.cardgame.infra.dao;

import com.example.cardgame.infra.entity.StandardCardEntity;
import com.example.cardgame.infra.entity.StandardCardEntityId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StandardCardDAO extends JpaRepository<StandardCardEntity, StandardCardEntityId> {
}
