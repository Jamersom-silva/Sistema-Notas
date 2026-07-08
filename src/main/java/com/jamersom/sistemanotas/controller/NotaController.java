package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.NotaRequestDTO;
import com.jamersom.sistemanotas.dto.NotaResponseDTO;
import com.jamersom.sistemanotas.service.NotaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jamersom.sistemanotas.dto.MediaResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @PostMapping
    public ResponseEntity<NotaResponseDTO> cadastrar(
            @RequestBody @Valid NotaRequestDTO requestDTO
    ) {
        NotaResponseDTO notaCadastrada = notaService.cadastrar(requestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(notaCadastrada);
    }

    @GetMapping
    public ResponseEntity<List<NotaResponseDTO>> listarTodos() {

        List<NotaResponseDTO> notas = notaService.listarTodos();

        return ResponseEntity.ok(notas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<NotaResponseDTO> buscarPorId(
            @PathVariable Long id
    ) {
        NotaResponseDTO nota = notaService.buscarPorId(id);

        return ResponseEntity.ok(nota);
    }

    @GetMapping("/aluno/{alunoId}")
    public ResponseEntity<List<NotaResponseDTO>> listarPorAluno(
            @PathVariable Long alunoId
    ) {
        List<NotaResponseDTO> notas = notaService.listarPorAluno(alunoId);

        return ResponseEntity.ok(notas);
    }

    @GetMapping("/disciplina/{disciplinaId}")
    public ResponseEntity<List<NotaResponseDTO>> listarPorDisciplina(
            @PathVariable Long disciplinaId
    ) {
        List<NotaResponseDTO> notas = notaService.listarPorDisciplina(disciplinaId);

        return ResponseEntity.ok(notas);
    }

    @GetMapping("/aluno/{alunoId}/disciplina/{disciplinaId}")
    public ResponseEntity<List<NotaResponseDTO>> listarPorAlunoEDisciplina(
            @PathVariable Long alunoId,
            @PathVariable Long disciplinaId
    ) {
        List<NotaResponseDTO> notas = notaService.listarPorAlunoEDisciplina(
                alunoId,
                disciplinaId
        );

        return ResponseEntity.ok(notas);
    }

    @GetMapping("/media/aluno/{alunoId}/disciplina/{disciplinaId}/bimestre/{bimestre}")
    public ResponseEntity<MediaResponseDTO> calcularMedia(
            @PathVariable Long alunoId,
            @PathVariable Long disciplinaId,
            @PathVariable Integer bimestre
    ) {
        MediaResponseDTO media = notaService.calcularMediaPorAlunoDisciplinaBimestre(
                alunoId,
                disciplinaId,
                bimestre
        );

        return ResponseEntity.ok(media);
    }

    @PutMapping("/{id}")
    public ResponseEntity<NotaResponseDTO> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid NotaRequestDTO requestDTO
    ) {
        NotaResponseDTO notaAtualizada = notaService.atualizar(id, requestDTO);

        return ResponseEntity.ok(notaAtualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id
    ) {
        notaService.excluir(id);

        return ResponseEntity.noContent().build();
    }
}