package org.example.usecasefoot.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "player")
@Data
@ToString(exclude = "playerTeams")
@EqualsAndHashCode(callSuper = false, exclude = "playerTeams")
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String position;

    @OneToMany(mappedBy = "player", fetch = FetchType.LAZY)
    private Set<PlayerTeam> playerTeams = new HashSet<>();

}
