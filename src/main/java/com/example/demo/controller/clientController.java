package com.example.demo.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.clientDTO;
import com.example.demo.entity.client;
import com.example.demo.service.clientService;
    
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/client")
@RequiredArgsConstructor
public class clientController {

    private final clientService service;

    @GetMapping
    public List<clientDTO> getAll() {
        return service.getAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<clientDTO> create(@RequestBody clientDTO dto) {
        client saved = service.save(toEntity(dto));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(toDto(saved));
    }

    @GetMapping("/{id}")
    public clientDTO getById(@PathVariable Long id) {
        return toDto(service.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // --- Métodos de conversión ---
    private clientDTO toDto(client c) {
        return new clientDTO(c.getId(), c.getName(), c.getEmail(), c.getPhone());
    }

    private client toEntity(clientDTO dto) {
        client c = new client();
        c.setId(dto.getId());
        c.setName(dto.getName());
        c.setEmail(dto.getEmail());
        c.setPhone(dto.getPhone());
        return c;
    }
}