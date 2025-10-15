package com.duzepesqueiro.domain.evento.dto;

import java.time.ZonedDateTime;

public class EventoInscricaoDTO {

    private Long id;
    private String nomeEvento;
    private ZonedDateTime dataInscricao;

    public EventoInscricaoDTO() {
    }

    public EventoInscricaoDTO(Long id, String nomeEvento, ZonedDateTime dataInscricao) {
        this.id = id;
        this.nomeEvento = nomeEvento;
        this.dataInscricao = dataInscricao;
    }

    public Long getId() {
        return id;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public ZonedDateTime getDataInscricao() {
        return dataInscricao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public void setDataInscricao(ZonedDateTime dataInscricao) {
        this.dataInscricao = dataInscricao;
    }
}
