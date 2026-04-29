package com.taskmanager.controller;

import com.taskmanager.dto.ColumnDto;
import com.taskmanager.service.ColumnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/columns")
@CrossOrigin(origins = "*")
public class ColumnController {

    @Autowired
    private ColumnService columnService;

    @GetMapping
    public List<ColumnDto> getAllColumns() {
        return columnService.getAllColumns();
    }

    @PostMapping
    public ColumnDto createColumn(@RequestBody ColumnDto dto) {
        return columnService.createColumn(dto);
    }

    @PutMapping("/{id}")
    public ColumnDto updateColumn(@PathVariable String id, @RequestBody ColumnDto dto) {
        return columnService.updateColumn(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteColumn(@PathVariable String id) {
        columnService.deleteColumn(id);
    }
}