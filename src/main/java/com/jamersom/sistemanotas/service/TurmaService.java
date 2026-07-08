package com.jamersom.sistemanotas.service;

import com.jamersom.sistemanotas.dto.TurmaRequestDTO;
import com.jamersom.sistemanotas.dto.TurmaResponseDTO;
import com.jamersom.sistemanotas.model.Turma;
import com.jamersom.sistemanotas.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    public TurmaResponseDTO cadastrar(TurmaRequestDTO requestDTO) {

        if (turmaRepository.existsByNomeAndAnoLetivo(
                requestDTO.getNome(),
                requestDTO.getAnoLetivo()
        )) {
            throw new RuntimeException("Já existe uma turma cadastrada com esse nome neste ano letivo.");
        }

        Turma turma = new Turma();

        turma.setNome(requestDTO.getNome());
        turma.setSerie(requestDTO.getSerie());
        turma.setTurno(requestDTO.getTurno());
        turma.setAnoLetivo(requestDTO.getAnoLetivo());
        turma.setStatus(requestDTO.getStatus());

        Turma turmaSalva = turmaRepository.save(turma);

        return converterParaResponseDTO(turmaSalva);
    }

    public List<TurmaResponseDTO> listarTodos() {

        return turmaRepository.findAll()
                .stream()
                .map(this::converterParaResponseDTO)
                .toList();
    }

    public TurmaResponseDTO buscarPorId(Long id) {

        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada."));

        return converterParaResponseDTO(turma);
    }

    public TurmaResponseDTO atualizar(Long id, TurmaRequestDTO requestDTO) {

        Turma turma = turmaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada."));

        boolean mudouNomeOuAno =
                !turma.getNome().equals(requestDTO.getNome())
                        || !turma.getAnoLetivo().equals(requestDTO.getAnoLetivo());

        if (mudouNomeOuAno &&
                turmaRepository.existsByNomeAndAnoLetivo(
                        requestDTO.getNome(),
                        requestDTO.getAnoLetivo()
                )) {
            throw new RuntimeException("Já existe uma turma cadastrada com esse nome neste ano letivo.");
        }

        turma.setNome(requestDTO.getNome());
        turma.setSerie(requestDTO.getSerie());
        turma.setTurno(requestDTO.getTurno());
        turma.setAnoLetivo(requestDTO.getAnoLetivo());
        turma.setStatus(requestDTO.getStatus());

        Turma turmaAtualizada = turmaRepository.save(turma);

        return converterParaResponseDTO(turmaAtualizada);
    }

    public void excluir(Long id) {

        if (!turmaRepository.existsById(id)) {
            throw new RuntimeException("Turma não encontrada.");
        }

        turmaRepository.deleteById(id);
    }

    private TurmaResponseDTO converterParaResponseDTO(Turma turma) {

        return new TurmaResponseDTO(
                turma.getId(),
                turma.getNome(),
                turma.getSerie(),
                turma.getTurno(),
                turma.getAnoLetivo(),
                turma.getStatus()
        );
    }
}