package com.example.cardgame.api.dto;

import java.util.List;

public record GameDTO(String id, List<PlayerDTO> players, ShoeDTO shoe) {}
