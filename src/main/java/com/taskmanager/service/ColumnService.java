package com.taskmanager.service;

import com.taskmanager.dto.ColumnDto;
import com.taskmanager.model.ColumnEntity;
import com.taskmanager.repository.ColumnRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColumnService {

    @Autowired
    private ColumnRepository columnRepository;

    public List<ColumnDto> getAllColumns() {
        return columnRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public ColumnDto createColumn(ColumnDto dto) {
        ColumnEntity entity = new ColumnEntity();
        entity.setTitle(dto.getTitle());
        entity.setColor(dto.getColor());
        entity = columnRepository.save(entity);
        return toDto(entity);
    }

    public ColumnDto updateColumn(String id, ColumnDto dto) {
        ColumnEntity entity = columnRepository.findById(Long.valueOf(id)).orElseThrow();
        entity.setTitle(dto.getTitle());
        entity.setColor(dto.getColor());
        entity = columnRepository.save(entity);
        return toDto(entity);
    }

    public void deleteColumn(String id) {
        columnRepository.deleteById(Long.valueOf(id));
    }

    private ColumnDto toDto(ColumnEntity entity) {
        ColumnDto dto = new ColumnDto();
        dto.setId(entity.getId().toString());
        dto.setTitle(entity.getTitle());
        dto.setColor(entity.getColor());
        return dto;
    }
}