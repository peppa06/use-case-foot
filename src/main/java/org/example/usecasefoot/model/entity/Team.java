package org.example.usecasefoot.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "team")
@Data
@ToString(exclude = "playerTeams")
@EqualsAndHashCode(callSuper = false, exclude = "playerTeams")
@RequiredArgsConstructor
@Builder
@AllArgsConstructor
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String budget;

    private String acronym;

    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY,
            cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<PlayerTeam> playerTeams = new HashSet<>();

}
