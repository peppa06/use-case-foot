package org.example.usecasefoot.model.entity;

import jakarta.persistence.*;
import lombok.Data;


/*
 * I chose to use a class for the join table
 * for more flexibility and better control of joints
 */
@Entity
@Table(name = "player_team")
@Data
public class PlayerTeam {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id")
    private Player player;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id")
    private Team team;

}

