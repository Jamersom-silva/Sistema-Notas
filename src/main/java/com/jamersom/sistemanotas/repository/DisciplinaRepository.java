package com.jamersom.sistemanotas.repository;

import com.jamersom.sistemanotas.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

    Optional<Disciplina> findByNome(String nome);

    boolean existsByNome(String nome);
}