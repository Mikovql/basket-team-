package com.example.as4.service.impl;

import com.example.as4.model.dto.PlayerDTO;
import com.example.as4.model.entity.Player;
import com.example.as4.repository.PlayerRepository;
import com.example.as4.service.PlayerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlayerServiceImpl implements PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public PlayerDTO create(PlayerDTO dto) {
        Player player = Player.builder()
                .name(dto.getName())
                .jersey(dto.getJersey())
                .team(dto.getTeam())
                .age(dto.getAge())
                .build();

        return mapToDTO(playerRepository.save(player));
    }

    @Override
    public PlayerDTO getById(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return mapToDTO(player);
    }

    @Override
    public List<PlayerDTO> getAll() {
        return playerRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PlayerDTO update(Long id, PlayerDTO dto) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));

        player.setName(dto.getName());
        player.setJersey(dto.getJersey());
        player.setTeam(dto.getTeam());
        player.setAge(dto.getAge());

        return mapToDTO(playerRepository.save(player));
    }

    @Override
    public void delete(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        playerRepository.delete(player);
    }

    private PlayerDTO mapToDTO(Player player) {
        return PlayerDTO.builder()
                .id(player.getId())
                .name(player.getName())
                .jersey(player.getJersey())
                .team(player.getTeam())
                .age(player.getAge())
                .build();
    }
}