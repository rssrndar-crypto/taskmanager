package com.taskmanager.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.taskmanager.dto.CardDto;
import com.taskmanager.model.Card;
import com.taskmanager.repository.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class CardService {

    @Autowired
    private CardRepository cardRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<CardDto> getAllCards() {
        return cardRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<CardDto> getCardsByColumn(String colId) {
        return cardRepository.findByColId(Long.valueOf(colId)).stream().map(this::toDto).collect(Collectors.toList());
    }

    public CardDto createCard(CardDto dto) {
        Card card = new Card();
        card.setColId(Long.valueOf(dto.getColId()));
        card.setTitle(dto.getTitle());
        card.setDescription(dto.getDesc());
        card.setLabels(dto.getLabels());
        card.setPriority(dto.getPriority());
        card.setDue(dto.getDue() != null ? LocalDate.parse(dto.getDue()) : null);
        card.setAssignee(dto.getAssignee());
        card.setAssigneeColor(dto.getAssigneeColor());
        try {
            card.setChecklist(objectMapper.writeValueAsString(dto.getChecklist()));
            card.setComments(objectMapper.writeValueAsString(dto.getComments()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        card.setCreatedAt(LocalDateTime.now());
        card = cardRepository.save(card);
        return toDto(card);
    }

    public CardDto updateCard(String id, CardDto dto) {
        Card card = cardRepository.findById(Long.valueOf(id)).orElseThrow();
        card.setColId(Long.valueOf(dto.getColId()));
        card.setTitle(dto.getTitle());
        card.setDescription(dto.getDesc());
        card.setLabels(dto.getLabels());
        card.setPriority(dto.getPriority());
        card.setDue(dto.getDue() != null ? LocalDate.parse(dto.getDue()) : null);
        card.setAssignee(dto.getAssignee());
        card.setAssigneeColor(dto.getAssigneeColor());
        try {
            card.setChecklist(objectMapper.writeValueAsString(dto.getChecklist()));
            card.setComments(objectMapper.writeValueAsString(dto.getComments()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        card = cardRepository.save(card);
        return toDto(card);
    }

    public void deleteCard(String id) {
        cardRepository.deleteById(Long.valueOf(id));
    }

    private CardDto toDto(Card card) {
        CardDto dto = new CardDto();
        dto.setId(card.getId().toString());
        dto.setColId(card.getColId().toString());
        dto.setTitle(card.getTitle());
        dto.setDesc(card.getDescription());
        dto.setLabels(card.getLabels());
        dto.setPriority(card.getPriority());
        dto.setDue(card.getDue() != null ? card.getDue().toString() : null);
        dto.setAssignee(card.getAssignee());
        dto.setAssigneeColor(card.getAssigneeColor());
        try {
            dto.setChecklist(objectMapper.readValue(card.getChecklist(), new TypeReference<List<Map<String, Object>>>() {}));
            dto.setComments(objectMapper.readValue(card.getComments(), new TypeReference<List<Map<String, Object>>>() {}));
        } catch (Exception e) {
            dto.setChecklist(List.of());
            dto.setComments(List.of());
        }
        dto.setCreatedAt(card.getCreatedAt().toEpochSecond(java.time.ZoneOffset.UTC) * 1000);
        return dto;
    }
}