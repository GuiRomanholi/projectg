package com.projectg.service;

import com.projectg.dto.MedicamentoRequestDTO;
import com.projectg.dto.MedicamentoResponseDTO;
import com.projectg.model.Medicamento;
import com.projectg.model.Usuario;
import com.projectg.repository.MedicamentoRepository;
import com.projectg.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class MedicamentoService {

    private final MedicamentoRepository medicamentoRepository;
    private final UsuarioRepository usuarioRepository;

    public MedicamentoService(MedicamentoRepository medicamentoRepository,
                              UsuarioRepository usuarioRepository) {
        this.medicamentoRepository = medicamentoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public MedicamentoResponseDTO criar(MedicamentoRequestDTO dto) {

        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Medicamento medicamento = new Medicamento();
        medicamento.setNome(dto.getNome());
        medicamento.setDosagem(dto.getDosagem());
        medicamento.setHorario(dto.getHorario());
        medicamento.setObservacoes(dto.getObservacoes());
        medicamento.setUsuario(usuario);

        Medicamento salvo = medicamentoRepository.save(medicamento);

        return new MedicamentoResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getDosagem(),
                salvo.getHorario(),
                salvo.getObservacoes()
        );
    }
}