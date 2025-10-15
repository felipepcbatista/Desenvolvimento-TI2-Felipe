package com.duzepesqueiro.domain.cliente.dto;

import java.time.ZonedDateTime;

public class HorarioOcupadoDTO {
    private ZonedDateTime dataHoraInicio;
    private ZonedDateTime dataHoraFim;

    public HorarioOcupadoDTO() {
    }

    public HorarioOcupadoDTO(ZonedDateTime dataHoraInicio, ZonedDateTime dataHoraFim) {
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraFim = dataHoraFim;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public ZonedDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(ZonedDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }
}
