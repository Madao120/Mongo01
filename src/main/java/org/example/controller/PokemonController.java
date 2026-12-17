package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Pokemon;
import org.example.repository.PokemonRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemons")
public class PokemonController {

    private final PokemonRepository pokemonRepository;

    public PokemonController(PokemonRepository pokemonRepository) {
        this.pokemonRepository = pokemonRepository;
    }

    @Operation(summary = "Crear un Pokemon")
    @PostMapping
    public Pokemon crear(@RequestBody Pokemon pokemon) {
        return pokemonRepository.save(pokemon);
    }

    @Operation(summary = "Listar todos os Pokemon")
    @GetMapping
    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    @Operation(summary = "Obter un Pokemon por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Pokemon> obter(@PathVariable String id) {
        return pokemonRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un Pokemon")
    @PutMapping("/{id}")
    public ResponseEntity<Pokemon> actualizar(@PathVariable String id, @RequestBody Pokemon detalles) {
        return pokemonRepository.findById(id).map(pokemon -> {
            pokemon.setNome(detalles.getNome());
            pokemon.setTipo(detalles.getTipo());
            pokemon.setNivel(detalles.getNivel());
            pokemon.setHabilidades(detalles.getHabilidades());
            return ResponseEntity.ok(pokemonRepository.save(pokemon));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un Pokemon")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!pokemonRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        pokemonRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
