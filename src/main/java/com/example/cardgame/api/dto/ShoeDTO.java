package com.example.cardgame.api.dto;

import java.util.List;

public record ShoeDTO(String id, List<StandardCardDTO> cards) {
}
