package org.example.usecasefoot.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.example.usecasefoot.model.dto.PlayerDto;
import org.example.usecasefoot.service.PlayerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @PostMapping
    @Operation(summary = "Create a player", description = "Create a player")
    public ResponseEntity<PlayerDto> create(@RequestBody PlayerDto playerDto) {
        PlayerDto dto = playerService.create(playerDto);
        URI location = URI.create("/players/" + dto.id());
        return ResponseEntity.created(location).body(dto);
    }
}
