package com.pokedex.pokedex.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class TipoPokemon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Enumerated(EnumType.STRING)
    private TipoEnum nome;

    @OneToMany(mappedBy = "tipoPokemon")
    private List<Pokemon> pokemons;
}
