/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cafe.manager.controller;

// package: com.cafe.manager.controller

import com.cafe.manager.dto.CafeTableDTO;
import com.cafe.manager.service.CafeTableService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tables")
public class CafeTableController {

    private final CafeTableService tableService;

    public CafeTableController(CafeTableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping
    public ResponseEntity<List<CafeTableDTO>> findAll() {
        return ResponseEntity.ok(tableService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CafeTableDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(tableService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CafeTableDTO> create(@Valid @RequestBody CafeTableDTO dto) {
        return ResponseEntity.ok(tableService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CafeTableDTO> update(@PathVariable Long id,
                                               @Valid @RequestBody CafeTableDTO dto) {
        return ResponseEntity.ok(tableService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        tableService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

