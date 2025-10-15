package com.duzepesqueiro.domain.aluguel.dto;

import java.time.ZonedDateTime;

public class TimelineRentalDTO {

    private Long id;
    private String nomeEquipamento;
    private String nomeCliente;
    private ZonedDateTime dataHoraInicio;
    private ZonedDateTime dataHoraDevolucaoPrevista;
    private String status; // "Em andamento" ou "Atrasado"
    private Integer progresso; // percentual (0–100)

    public TimelineRentalDTO() {
    }

    public TimelineRentalDTO(Long id, String nomeEquipamento, String nomeCliente,
            ZonedDateTime dataHoraInicio, ZonedDateTime dataHoraDevolucaoPrevista,
            String status, Integer progresso) {
        this.id = id;
        this.nomeEquipamento = nomeEquipamento;
        this.nomeCliente = nomeCliente;
        this.dataHoraInicio = dataHoraInicio;
        this.dataHoraDevolucaoPrevista = dataHoraDevolucaoPrevista;
        this.status = status;
        this.progresso = progresso;
    }

    // getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeEquipamento() {
        return nomeEquipamento;
    }

    public void setNomeEquipamento(String nomeEquipamento) {
        this.nomeEquipamento = nomeEquipamento;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public ZonedDateTime getDataHoraDevolucaoPrevista() {
        return dataHoraDevolucaoPrevista;
    }

    public void setDataHoraDevolucaoPrevista(ZonedDateTime dataHoraDevolucaoPrevista) {
        this.dataHoraDevolucaoPrevista = dataHoraDevolucaoPrevista;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Integer getProgresso() {
        return progresso;
    }

    public void setProgresso(Integer progresso) {
        this.progresso = progresso;
    }
}
