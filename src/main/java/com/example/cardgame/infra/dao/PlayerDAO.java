package com.example.cardgame.infra.dao;

import com.example.cardgame.infra.entity.PlayerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerDAO extends JpaRepository<PlayerEntity, String> {
}
