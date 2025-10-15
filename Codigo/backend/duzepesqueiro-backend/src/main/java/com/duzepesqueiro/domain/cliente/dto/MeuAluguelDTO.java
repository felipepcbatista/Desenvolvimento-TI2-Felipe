package com.duzepesqueiro.domain.cliente.dto;

import java.time.ZonedDateTime;

public class MeuAluguelDTO {
    private String nomeEquipamento;
    private ZonedDateTime dataAluguel;
    private Integer duracaoEmHoras;
    private String statusAluguel; // "Em andamento", "Atrasado", "Devolvido"

    public MeuAluguelDTO() {
    }

    public MeuAluguelDTO(String nomeEquipamento, ZonedDateTime dataAluguel, Integer duracaoEmHoras,
            String statusAluguel) {
        this.nomeEquipamento = nomeEquipamento;
        this.dataAluguel = dataAluguel;
        this.duracaoEmHoras = duracaoEmHoras;
        this.statusAluguel = statusAluguel;
    }

    public String getNomeEquipamento() {
        return nomeEquipamento;
    }

    public ZonedDateTime getDataAluguel() {
        return dataAluguel;
    }

    public Integer getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public String getStatusAluguel() {
        return statusAluguel;
    }

    public void setNomeEquipamento(String nomeEquipamento) {
        this.nomeEquipamento = nomeEquipamento;
    }

    public void setDataAluguel(ZonedDateTime dataAluguel) {
        this.dataAluguel = dataAluguel;
    }

    public void setDuracaoEmHoras(Integer duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }

    public void setStatusAluguel(String statusAluguel) {
        this.statusAluguel = statusAluguel;
    }
}
