package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.client;
import com.example.demo.repository.clientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class clientService {

    private final clientRepository repository;

    public List<client> getAll() {
        return repository.findAll();
    }

    public client save(client client) {
        return repository.save(client);
    }

    public client getById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}