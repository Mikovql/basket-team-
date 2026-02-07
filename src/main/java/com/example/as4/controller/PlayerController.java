package com.example.as4.controller;

import com.example.as4.model.dto.PlayerDTO;
import com.example.as4.service.PlayerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerService playerService;

    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @PostMapping
    public PlayerDTO create(@RequestBody PlayerDTO dto) {
        return playerService.create(dto);
    }

    @GetMapping("/{id}")
    public PlayerDTO getById(@PathVariable Long id) {
        return playerService.getById(id);
    }

    @GetMapping
    public List<PlayerDTO> getAll() {
        return playerService.getAll();
    }

    @PutMapping("/{id}")
    public PlayerDTO update(@PathVariable Long id, @RequestBody PlayerDTO dto) {
        return playerService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        playerService.delete(id);
    }
}