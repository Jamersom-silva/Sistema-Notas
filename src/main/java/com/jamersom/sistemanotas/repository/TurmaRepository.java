package com.jamersom.sistemanotas.repository;

import com.jamersom.sistemanotas.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TurmaRepository extends JpaRepository<Turma, Long> {

    Optional<Turma> findByNomeAndAnoLetivo(String nome, Integer anoLetivo);

    boolean existsByNomeAndAnoLetivo(String nome, Integer anoLetivo);
}