package org.example.usecasefoot.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.usecasefoot.model.dto.PlayerDto;
import org.example.usecasefoot.model.entity.Player;
import org.example.usecasefoot.repository.PlayerRepository;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class PlayerService {
    private final PlayerRepository playerRepository;

    public PlayerDto create(PlayerDto dto) {
        log.info("Creating player: {}", dto);
        Player player = toEntity(dto);
        Player savedPlayer = playerRepository.save(player);
        return toDto(savedPlayer);
    }

    private Player toEntity(PlayerDto dto) {
        log.info("Mapping to entity player...");
        return Player.builder().name(dto.name()).position(dto.position()).build();
    }

    private PlayerDto toDto(Player player) {
        log.info("Mapping to dto player...");
        return new PlayerDto(player.getId(), player.getName(), player.getPosition());
    }
}
