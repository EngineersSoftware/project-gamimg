package com.devseniorcode.andresh.project_gamimg.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "gamers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Gamer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    @NotBlank(message = "El nickname no puede estar vacio")
    @Size(min = 3, max = 50, message = "El nickname debe tener entre 3 y 50 caracteres")
    private String nickname;

    @Column(nullable = false, length = 60)
    @NotBlank(message = "El pais no puede estar vacio")
    private String country;

    @Positive(message = "El ranking debe ser un numero positivo")
    @Column(nullable = false)
    private Integer ranking;

    @ManyToMany
    @JoinTable(
        name = "gamers_teams",
        joinColumns = @JoinColumn(name = "gamer_id"),
        inverseJoinColumns = @JoinColumn(name = "team_id")
    )
    @JsonManagedReference
    @Builder.Default
    private List<Team> teams = new ArrayList<>();

}
