package com.projectg.dto;

import java.time.LocalTime;

public class MedicamentoRequestDTO {

    private String nome;
    private String dosagem;
    private LocalTime horario;
    private String observacoes;
    private Long usuarioId;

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

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDosagem(String dosagem) {
        this.dosagem = dosagem;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}