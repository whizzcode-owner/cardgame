package com.example.cardgame.infra.dao;

import com.example.cardgame.infra.entity.ShoeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShoeDAO extends JpaRepository<ShoeEntity, String> {
}
