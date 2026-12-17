package org.example.controller;

import io.swagger.v3.oas.annotations.Operation;
import org.example.model.Adestrador;
import org.example.repository.AdestradorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/adestradores")
public class AdestradorController {

    private final AdestradorRepository adestradorRepository;

    public AdestradorController(AdestradorRepository adestradorRepository) {
        this.adestradorRepository = adestradorRepository;
    }

    @Operation(summary = "Crear un adestrador")
    @PostMapping
    public Adestrador crear(@RequestBody Adestrador adestrador) {
        return adestradorRepository.save(adestrador);
    }

    @Operation(summary = "Listar todos os adestradores")
    @GetMapping
    public List<Adestrador> listar() {
        return adestradorRepository.findAll();
    }

    @Operation(summary = "Obter un adestrador por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Adestrador> obter(@PathVariable String id) {
        return adestradorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un adestrador")
    @PutMapping("/{id}")
    public ResponseEntity<Adestrador> actualizar(@PathVariable String id,
                                                  @RequestBody Adestrador detalles) {
        return adestradorRepository.findById(id).map(adestrador -> {
            adestrador.setNome(detalles.getNome());
            adestrador.setIdade(detalles.getIdade());
            adestrador.setCidade(detalles.getCidade());
            return ResponseEntity.ok(adestradorRepository.save(adestrador));
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un adestrador")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable String id) {
        if (!adestradorRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        adestradorRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
