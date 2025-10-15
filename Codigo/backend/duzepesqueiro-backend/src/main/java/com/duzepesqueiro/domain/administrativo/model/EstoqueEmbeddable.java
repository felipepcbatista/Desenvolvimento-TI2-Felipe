package com.duzepesqueiro.domain.administrativo.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class EstoqueEmbeddable {

    private Integer quantidadeAtual;
    private Integer limiteMinimo;
    private Integer limiteMaximo;

    // Getters e Setters
    public Integer getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(Integer quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public Integer getLimiteMinimo() {
        return limiteMinimo;
    }

    public void setLimiteMinimo(Integer limiteMinimo) {
        this.limiteMinimo = limiteMinimo;
    }

    public Integer getLimiteMaximo() {
        return limiteMaximo;
    }

    public void setLimiteMaximo(Integer limiteMaximo) {
        this.limiteMaximo = limiteMaximo;
    }
}
