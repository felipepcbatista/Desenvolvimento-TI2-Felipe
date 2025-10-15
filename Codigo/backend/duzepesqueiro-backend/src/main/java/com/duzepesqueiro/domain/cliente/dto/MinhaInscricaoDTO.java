package com.duzepesqueiro.domain.cliente.dto;

import java.time.ZonedDateTime;

public class MinhaInscricaoDTO {
    private String nomeEvento;
    private ZonedDateTime dataEvento;
    private String statusEvento;

    public MinhaInscricaoDTO() {
    }

    public MinhaInscricaoDTO(String nomeEvento, ZonedDateTime dataEvento, String statusEvento) {
        this.nomeEvento = nomeEvento;
        this.dataEvento = dataEvento;
        this.statusEvento = statusEvento;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public ZonedDateTime getDataEvento() {
        return dataEvento;
    }

    public String getStatusEvento() {
        return statusEvento;
    }

    public void setNomeEvento(String nomeEvento) {
        this.nomeEvento = nomeEvento;
    }

    public void setDataEvento(ZonedDateTime dataEvento) {
        this.dataEvento = dataEvento;
    }

    public void setStatusEvento(String statusEvento) {
        this.statusEvento = statusEvento;
    }
}
