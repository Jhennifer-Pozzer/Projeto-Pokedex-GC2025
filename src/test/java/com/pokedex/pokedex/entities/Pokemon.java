package com.pokedex.pokedex.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private float altura;
    private float peso;

    @ManyToOne
    @JoinColumn(name = "tipo_pokemon_id")
    private TipoPokemon tipoPokemon;
}

