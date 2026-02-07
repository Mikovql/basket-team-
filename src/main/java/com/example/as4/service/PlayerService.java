package com.example.as4.service;

import com.example.as4.model.dto.PlayerDTO;

import java.util.List;

public interface PlayerService {

    PlayerDTO create(PlayerDTO dto);

    PlayerDTO getById(Long id);

    List<PlayerDTO> getAll();

    PlayerDTO update(Long id, PlayerDTO dto);

    void delete(Long id);
}