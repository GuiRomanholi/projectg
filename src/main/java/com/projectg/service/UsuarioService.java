package com.projectg.service;

import com.projectg.dto.MedicamentoResponseDTO;
import com.projectg.dto.UsuarioRequestDTO;
import com.projectg.dto.UsuarioResponseDTO;
import com.projectg.model.Usuario;
import com.projectg.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public UsuarioResponseDTO criar(UsuarioRequestDTO dto) {

        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setIdade(dto.getIdade());
        usuario.setSenha(dto.getSenha());

        Usuario salvo = usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(
                salvo.getId(),
                salvo.getNome(),
                salvo.getIdade(),
                List.of()
        );
    }

    public List<UsuarioResponseDTO> listar() {
        return usuarioRepository.findAll()
                .stream()
                .map(u -> new UsuarioResponseDTO(
                        u.getId(),
                        u.getNome(),
                        u.getIdade(),
                        u.getMedicamentos() == null ? List.of() :
                                u.getMedicamentos().stream()
                                        .map(m -> new MedicamentoResponseDTO(
                                                m.getId(),
                                                m.getNome(),
                                                m.getDosagem(),
                                                m.getHorario(),
                                                m.getObservacoes()
                                        )).collect(Collectors.toList())
                ))
                .collect(Collectors.toList());
    }
}