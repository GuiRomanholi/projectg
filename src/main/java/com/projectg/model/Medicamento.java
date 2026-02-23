package com.projectg.model;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@Table(name = "medicamentos")
public class Medicamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String dosagem;

    @Column(nullable = false)
    private LocalTime horario;

    @Column
    private String observacoes;

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    public Medicamento() {
    }

    public Medicamento(Long id, String nome, String dosagem, LocalTime horario, String observacoes) {
        this.id = id;
        this.nome = nome;
        this.dosagem = dosagem;
        this.horario = horario;
        this.observacoes = observacoes;
    }

    // Getters e Setters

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

    public Usuario getUsuario() {
        return usuario;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
