package com.duzepesqueiro.domain.administrativo.dto;

import java.math.BigDecimal;

public class SugestaoReposicaoDTO {

    private Long idProduto;
    private String sku;
    private String nomeProduto;
    private String fornecedor;
    private Integer quantidadeAtual;
    private Integer limiteMinimo;
    private BigDecimal precoCusto;

    public SugestaoReposicaoDTO() {
    }

    public SugestaoReposicaoDTO(Long idProduto, String sku, String nomeProduto, String fornecedor,
            Integer quantidadeAtual, Integer limiteMinimo, BigDecimal precoCusto) {
        this.idProduto = idProduto;
        this.sku = sku;
        this.nomeProduto = nomeProduto;
        this.fornecedor = fornecedor;
        this.quantidadeAtual = quantidadeAtual;
        this.limiteMinimo = limiteMinimo;
        this.precoCusto = precoCusto;
    }

    // Getters e Setters
    public Long getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(Long idProduto) {
        this.idProduto = idProduto;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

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

    public BigDecimal getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(BigDecimal precoCusto) {
        this.precoCusto = precoCusto;
    }
}
