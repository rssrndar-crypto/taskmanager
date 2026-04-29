package com.taskmanager.controller;

import com.taskmanager.dto.CardDto;
import com.taskmanager.service.CardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
@CrossOrigin(origins = "*")
public class CardController {

    @Autowired
    private CardService cardService;

    @GetMapping
    public List<CardDto> getAllCards() {
        return cardService.getAllCards();
    }

    @GetMapping("/column/{colId}")
    public List<CardDto> getCardsByColumn(@PathVariable String colId) {
        return cardService.getCardsByColumn(colId);
    }

    @PostMapping
    public CardDto createCard(@RequestBody CardDto dto) {
        return cardService.createCard(dto);
    }

    @PutMapping("/{id}")
    public CardDto updateCard(@PathVariable String id, @RequestBody CardDto dto) {
        return cardService.updateCard(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteCard(@PathVariable String id) {
        cardService.deleteCard(id);
    }
}