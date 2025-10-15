package com.duzepesqueiro.domain.aluguel.dto;

public class FinalizarRentalRequest {
    private String condicaoDevolucao; // EXCELENTE, BOM, DANIFICADO

    public String getCondicaoDevolucao() {
        return condicaoDevolucao;
    }

    public void setCondicaoDevolucao(String condicaoDevolucao) {
        this.condicaoDevolucao = condicaoDevolucao;
    }
}
