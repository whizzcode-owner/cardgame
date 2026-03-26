package com.example.cardgame.api.controller;

import com.example.cardgame.api.dto.CreateShoeDTO;
import com.example.cardgame.core.service.ShoeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/shoes")
public record ShoeController(ShoeService shoeService) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createShoe(@RequestBody CreateShoeDTO dto) {
        return this.shoeService.create(dto.numberOfDecks());
    }
}
