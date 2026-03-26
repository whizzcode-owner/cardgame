package com.example.cardgame.infra.dao;

import com.example.cardgame.infra.entity.GameEntity;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GameDAO extends JpaRepository<GameEntity, String> {
}
