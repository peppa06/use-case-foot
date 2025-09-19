package org.example.usecasefoot.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.usecasefoot.model.dto.TeamCreateDto;
import org.example.usecasefoot.model.dto.TeamDto;
import org.example.usecasefoot.service.TeamService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;

import static org.example.usecasefoot.service.TeamService.ALLOWED_SORT_FIELDS;

@RestController
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @Operation(summary = "Get paginated and sorted teams", description = "Retrieve the list of teams, sorted and paginated" +
            "default sort order is asc, for example to sort by name desc put name,desc in sort param." +
            "Available sort fields are id, name, budget, acronym")
    @GetMapping
    public ResponseEntity<Page<TeamDto>> getTeams(@PageableDefault(sort = "name") Pageable pageable) {
        //Better to use also a pageResponse Dto
        pageable.getSort().stream().forEach(sort -> {
            if(!ALLOWED_SORT_FIELDS.contains(sort.getProperty())) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid sort field: " + sort.getProperty());
            }
        });

        Page<TeamDto> teamDtos = teamService.findAll(pageable);
        return ResponseEntity.ok(teamDtos);
    }

    /*
     * player list is found based on id but a unique constraint could also be applied,
     * and we could have found them based on their name.
     * Same for teams: no unique constraint applied on name and/or acronym, but it is possible
     * Here if an existing name is used a second team is created.
     * I keep it more simple because it was not asked
     */
    @PostMapping
    @Operation(summary = "Create a team", description = "Create a team, players are not mandatory, they are retrieved based on their id" +
            "ex: players: [{id: 1},{id: 2}]")
    public ResponseEntity<TeamDto> createTeam(@Valid @RequestBody TeamCreateDto teamDto) {
        TeamDto savedDto = teamService.create(teamDto);
        URI location = URI.create("/teams/" + savedDto.id());
        return ResponseEntity.created(location).body(savedDto);
    }

}
