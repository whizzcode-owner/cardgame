package com.example.cardgame.api.dto;

import java.util.List;

public record PlayerDTO(
        String id,
        String username,
        List<StandardCardDTO> cards,
        int totalCardValue
) {
}
