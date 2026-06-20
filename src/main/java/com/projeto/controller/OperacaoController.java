package com.projeto.controller;

import com.projeto.dto.OperacaoDTO;
import com.projeto.model.OperacaoEntity;
import com.projeto.repository.OperacaoRepository;
import com.projeto.service.OperacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/operacoes")
public class OperacaoController {

    @Autowired
    private OperacaoService service;

    @Autowired
    private OperacaoRepository repository;

    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid OperacaoDTO dto) {

        try {

            OperacaoEntity operacao =
                    service.cadastrar(dto);

            return ResponseEntity
                    .created(URI.create(
                            "/api/operacoes/" + operacao.getId()))
                    .body(operacao);

        } catch (Exception e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<OperacaoEntity>> listarTodos() {

        List<OperacaoEntity> lista =
                repository.findAll();

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperacaoEntity> buscarPorId(
            @PathVariable Long id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/carteira/{carteiraId}")
    public ResponseEntity<List<OperacaoEntity>> listarPorCarteira(
            @PathVariable Long carteiraId) {

        List<OperacaoEntity> lista =
                repository.findByCarteiraId(carteiraId);

        if (lista.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(lista);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid OperacaoDTO dto) {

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