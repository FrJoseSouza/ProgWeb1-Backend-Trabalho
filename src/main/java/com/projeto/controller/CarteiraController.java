package com.projeto.controller;

import com.projeto.dto.CarteiraDTO;
import com.projeto.model.CarteiraEntity;
import com.projeto.repository.CarteiraRepository;
import com.projeto.service.CarteiraService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/carteiras")
public class CarteiraController {

    @Autowired
    private CarteiraService service;

    @Autowired
    private CarteiraRepository repository;

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid CarteiraDTO dto) {

        try {

            CarteiraEntity carteira = service.cadastrar(dto);

            return ResponseEntity
                    .created(URI.create("/api/carteiras/" + carteira.getId()))
                    .body(carteira);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<CarteiraEntity>> listarTodos() {

        List<CarteiraEntity> lista = repository.findAll();

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarteiraEntity> buscarPorId(@PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<CarteiraEntity>> listarPorUsuario(
            @PathVariable Long usuarioId) {

        List<CarteiraEntity> lista =
                repository.findByUsuarioId(usuarioId);

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid CarteiraDTO dto) {

        try {

            return ResponseEntity.ok(
                    service.atualizar(id, dto)
            );

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        if (repository.existsById(id)) {

            repository.deleteById(id);

            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}