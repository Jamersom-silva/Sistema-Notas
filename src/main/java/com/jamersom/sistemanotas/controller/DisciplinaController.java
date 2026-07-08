package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.DisciplinaRequestDTO;
import com.jamersom.sistemanotas.dto.DisciplinaResponseDTO;
import com.jamersom.sistemanotas.service.DisciplinaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    @PostMapping
    public ResponseEntity<DisciplinaResponseDTO> cadastrar(
            @RequestBody @Valid DisciplinaRequestDTO requestDTO
    ) {
        DisciplinaResponseDTO disciplinaCadastrada = disciplinaService.cadastrar(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(disciplinaCadastrada);
    }

    @GetMapping
    public ResponseEntity<List<DisciplinaResponseDTO>> listarTodos() {

        List<DisciplinaResponseDTO> disciplinas = disciplinaService.listarTodos();

        return ResponseEntity.ok(disciplinas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisciplinaResponseDTO> buscarPorId(
            @PathVariable Long id
    ) {
        DisciplinaResponseDTO disciplina = disciplinaService.buscarPorId(id);

        return ResponseEntity.ok(disciplina);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisciplinaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid DisciplinaRequestDTO requestDTO
    ) {
        DisciplinaResponseDTO disciplinaAtualizada = disciplinaService.atualizar(id, requestDTO);

        return ResponseEntity.ok(disciplinaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        disciplinaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}