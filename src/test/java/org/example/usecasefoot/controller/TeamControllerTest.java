package org.example.usecasefoot.controller;

import org.example.usecasefoot.model.dto.PlayerDto;
import org.example.usecasefoot.model.dto.TeamDto;
import org.example.usecasefoot.service.TeamService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TeamControllerTest {

    @Mock
    private TeamService teamService;

    @InjectMocks
    private TeamController teamController;

    private Pageable pageable;
    Page<TeamDto> teamDtoPage;

    @BeforeEach
    public void setup() {
        Set<PlayerDto> players = new HashSet<>();
        TeamDto teamDto = new TeamDto(1L, "test", "T", "800M", players);

        TeamDto teamDto2 = new TeamDto(12L, "test2", "T2", "850M", players);

        List<TeamDto> teamDtoList = Arrays.asList(teamDto2, teamDto);

        teamDtoPage = new PageImpl<>(teamDtoList);

        pageable = PageRequest.of(0, 10);
    }

    @Test
    public void testGetAllTeams() {
        // Given
        when(teamService.findAll(pageable)).thenReturn(teamDtoPage);

        // When
        ResponseEntity<Page<TeamDto>> result = teamController.getTeams(pageable);

        // Then
        assertNotNull(result);
        assertEquals(2, Objects.requireNonNull(result.getBody()).getTotalElements());
        verify(teamService, times(1)).findAll(pageable);
    }
}
