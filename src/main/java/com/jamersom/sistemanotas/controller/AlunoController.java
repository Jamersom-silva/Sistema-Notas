package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.AlunoRequestDTO;
import com.jamersom.sistemanotas.dto.AlunoResponseDTO;
import com.jamersom.sistemanotas.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<AlunoResponseDTO> cadastrar(
            @RequestBody @Valid AlunoRequestDTO requestDTO
    ) {
        AlunoResponseDTO alunoCadastrado = alunoService.cadastrar(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(alunoCadastrado);
    }

    @GetMapping
    public ResponseEntity<List<AlunoResponseDTO>> listarTodos() {

        List<AlunoResponseDTO> alunos = alunoService.listarTodos();

        return ResponseEntity.ok(alunos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> buscarPorId(
            @PathVariable Long id
    ) {
        AlunoResponseDTO aluno = alunoService.buscarPorId(id);

        return ResponseEntity.ok(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid AlunoRequestDTO requestDTO
    ) {
        AlunoResponseDTO alunoAtualizado = alunoService.atualizar(id, requestDTO);

        return ResponseEntity.ok(alunoAtualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        alunoService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}