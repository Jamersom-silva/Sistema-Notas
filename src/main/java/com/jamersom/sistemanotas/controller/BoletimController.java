package com.jamersom.sistemanotas.controller;

import com.jamersom.sistemanotas.dto.BoletimResponseDTO;
import com.jamersom.sistemanotas.service.BoletimService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/boletins")
public class BoletimController {

    private final BoletimService boletimService;

    public BoletimController(BoletimService boletimService) {
        this.boletimService = boletimService;
    }

    @GetMapping("/aluno/{alunoId}/bimestre/{bimestre}")
    public ResponseEntity<BoletimResponseDTO> gerarBoletimPorAlunoEBimestre(
            @PathVariable Long alunoId,
            @PathVariable Integer bimestre
    ) {
        BoletimResponseDTO boletim = boletimService.gerarBoletimPorAlunoEBimestre(
                alunoId,
                bimestre
        );

        return ResponseEntity.ok(boletim);
    }
}