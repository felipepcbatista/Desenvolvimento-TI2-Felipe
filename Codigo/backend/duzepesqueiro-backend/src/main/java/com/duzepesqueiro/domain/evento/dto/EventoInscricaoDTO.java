package com.duzepesqueiro.domain.evento.dto;

import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;
import com.duzepesqueiro.domain.evento.model.EventoModel;

public class EventoInscricaoDTO {
    private String nome;
    private Integer idade;
    private String telefone;

    // --- Getters e Setters ---
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getIdade() {
        return idade;
    }
    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    // --- Conversões ---
    public EventoInscricaoModel toEntity(EventoModel evento) {
        EventoInscricaoModel model = new EventoInscricaoModel();
        model.setNome(this.nome);
        model.setIdade(this.idade);
        model.setTelefone(this.telefone);
        model.setEvento(evento);
        return model;
    }
}
