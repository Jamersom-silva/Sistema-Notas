package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.TurmaRequestDTO;
import com.jamersom.sistemanotas.dto.TurmaResponseDTO;
import com.jamersom.sistemanotas.service.TurmaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    public TurmaController(TurmaService turmaService) {
        this.turmaService = turmaService;
    }

    @PostMapping
    public ResponseEntity<TurmaResponseDTO> cadastrar(
            @RequestBody @Valid TurmaRequestDTO requestDTO
    ) {
        TurmaResponseDTO turmaCadastrada = turmaService.cadastrar(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(turmaCadastrada);
    }

    @GetMapping
    public ResponseEntity<List<TurmaResponseDTO>> listarTodos() {

        List<TurmaResponseDTO> turmas = turmaService.listarTodos();

        return ResponseEntity.ok(turmas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> buscarPorId(
            @PathVariable Long id
    ) {
        TurmaResponseDTO turma = turmaService.buscarPorId(id);

        return ResponseEntity.ok(turma);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid TurmaRequestDTO requestDTO
    ) {
        TurmaResponseDTO turmaAtualizada = turmaService.atualizar(id, requestDTO);

        return ResponseEntity.ok(turmaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        turmaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}