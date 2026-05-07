package com.devseniorcode.andresh.project_gamimg.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tournaments")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tournament {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del torneo es requerido")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "La ciudad del torneo es requerida")
    @Column(nullable = false, length = 100)
    private String city;

    @Positive(message = "El premio debe ser un valor positivo")
    @Column(nullable = false)
    private Double prizeAmount;

    @OneToMany(mappedBy = "tournament", cascade = CascadeType.ALL)
    @JsonManagedReference
    @Builder.Default
    private List<Match> matches = new ArrayList<>();
}
