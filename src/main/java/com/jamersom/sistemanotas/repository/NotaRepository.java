package com.jamersom.sistemanotas.repository;

import com.jamersom.sistemanotas.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Long> {

    List<Nota> findByAlunoId(Long alunoId);

    List<Nota> findByDisciplinaId(Long disciplinaId);

    List<Nota> findByAlunoIdAndDisciplinaId(Long alunoId, Long disciplinaId);

    List<Nota> findByAlunoIdAndDisciplinaIdAndBimestre(
            Long alunoId,
            Long disciplinaId,
            Integer bimestre
    );
}