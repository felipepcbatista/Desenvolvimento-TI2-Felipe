package com.duzepesqueiro.domain.overview.dto;

import java.math.BigDecimal;

public class ReceitaPorCategoriaDTO {
    private String categoria;
    private BigDecimal receita;

    public ReceitaPorCategoriaDTO(String categoria, BigDecimal receita) {
        this.categoria = categoria;
        this.receita = receita;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getReceita() {
        return receita;
    }
}
