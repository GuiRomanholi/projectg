package com.projectg.dto;

import java.time.LocalTime;

public class MedicamentoResponseDTO {

    private Long id;
    private String nome;
    private String dosagem;
    private LocalTime horario;
    private String observacoes;

    public MedicamentoResponseDTO(Long id, String nome, String dosagem, LocalTime horario, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.dosagem = dosagem;
        this.horario = horario;
        this.observacoes = observacoes;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDosagem() {
        return dosagem;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public String getObservacoes() {
        return observacoes;
    }
}