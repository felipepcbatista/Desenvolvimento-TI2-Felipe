package com.duzepesqueiro.domain.cliente.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.time.ZonedDateTime;

public class ReservaAluguelRequestDTO {

    @NotNull
    private Long itemEstoqueId;

    @NotNull
    @Future
    private ZonedDateTime dataHoraInicio;

    @NotNull
    @Min(1)
    private Integer duracaoEmHoras;

    public Long getItemEstoqueId() {
        return itemEstoqueId;
    }

    public void setItemEstoqueId(Long itemEstoqueId) {
        this.itemEstoqueId = itemEstoqueId;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public Integer getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public void setDuracaoEmHoras(Integer duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }
}
