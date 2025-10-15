package com.duzepesqueiro.domain.administrativo.model;

import jakarta.persistence.Embeddable;
import java.math.BigDecimal;

@Embeddable
public class PrecoEmbeddable {

    private BigDecimal custo;
    private BigDecimal venda;
    private BigDecimal aluguelPorHora;

    // Getters e Setters
    public BigDecimal getCusto() {
        return custo;
    }

    public void setCusto(BigDecimal custo) {
        this.custo = custo;
    }

    public BigDecimal getVenda() {
        return venda;
    }

    public void setVenda(BigDecimal venda) {
        this.venda = venda;
    }

    public BigDecimal getAluguelPorHora() {
        return aluguelPorHora;
    }

    public void setAluguelPorHora(BigDecimal aluguelPorHora) {
        this.aluguelPorHora = aluguelPorHora;
    }
}
