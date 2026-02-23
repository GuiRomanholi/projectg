package com.projectg.dto;

import java.util.List;

public class UsuarioResponseDTO {

    private Long id;
    private String nome;
    private Integer idade;
    private List<MedicamentoResponseDTO> medicamentos;

    public UsuarioResponseDTO(Long id, String nome, Integer idade, List<MedicamentoResponseDTO> medicamentos) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.medicamentos = medicamentos;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public List<MedicamentoResponseDTO> getMedicamentos() {
        return medicamentos;
    }
}