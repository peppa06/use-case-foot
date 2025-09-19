package org.example.usecasefoot.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.usecasefoot.model.dto.PlayerDto;
import org.example.usecasefoot.model.dto.PlayerIdDto;
import org.example.usecasefoot.model.dto.TeamCreateDto;
import org.example.usecasefoot.model.dto.TeamDto;
import org.example.usecasefoot.model.entity.Player;
import org.example.usecasefoot.model.entity.PlayerTeam;
import org.example.usecasefoot.model.entity.Team;
import org.example.usecasefoot.repository.PlayerRepository;
import org.example.usecasefoot.repository.TeamRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    private final PlayerRepository playerRepository;

    public static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "budget", "acronym");

    public Page<TeamDto> findAll(Pageable pageable) {
        log.info("Finding teams with pageable {}", pageable);
        return teamRepository.findAll(pageable).map(this::toDto);
    }

    @Transactional
    public TeamDto create(TeamCreateDto teamDto) {
        log.info("Creating team {}", teamDto);
        Team team = toEntity(teamDto);
        Set<PlayerTeam> playerTeams = new HashSet<>();

        for (PlayerIdDto id : teamDto.players()) {
            //Check if player exists
            Player player = new Player();
            if (id != null) {
                player = playerRepository.findById(id.id())
                        .orElseThrow(() -> new RuntimeException("Player not found: " + id.id()));
            }

            //Create join entity
            PlayerTeam playerTeam = new PlayerTeam();
            playerTeam.setTeam(team);
            playerTeam.setPlayer(player);

            playerTeams.add(playerTeam);
        }
        team.setPlayerTeams(playerTeams);

        //cascade will save playerTeam
        Team created = teamRepository.save(team);
        return toDto(created);
    }

    /*
     * Better to use MapStruct library but here model is very simple
     */
    private TeamDto toDto(Team team) {
        log.info("Mapping team dto...");
        Set<PlayerDto> players = new HashSet<>();

        if (team.getPlayerTeams() != null && !team.getPlayerTeams().isEmpty()) {
            players = team.getPlayerTeams().stream()
                    .map(pt -> new PlayerDto(
                            pt.getPlayer().getId(),
                            pt.getPlayer().getName(),
                            pt.getPlayer().getPosition()
                    ))
                    .collect(Collectors.toSet());
        }

        return new TeamDto(team.getId(), team.getName(), team.getAcronym(), team.getBudget(), players);
    }

    private Team toEntity(TeamCreateDto dto) {
        log.info("Mapping team entity...");
        return Team.builder().acronym(dto.acronym()).name(dto.name()).budget(dto.budget()).build();
    }

}
