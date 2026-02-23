package com.projectg.dto;

public class UsuarioRequestDTO {

    private String nome;
    private Integer idade;
    private String senha;

    public String getNome() {
        return nome;
    }

    public Integer getIdade() {
        return idade;
    }

    public String getSenha() {
        return senha;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}