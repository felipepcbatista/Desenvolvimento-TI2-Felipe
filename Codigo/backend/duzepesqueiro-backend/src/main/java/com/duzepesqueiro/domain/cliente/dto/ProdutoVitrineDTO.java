package com.duzepesqueiro.domain.cliente.dto;

import java.math.BigDecimal;

public class ProdutoVitrineDTO {
    private Long id;
    private String nome;
    private String descricao;
    private String categoria;
    private BigDecimal precoVenda;
    private Integer quantidadeAtual;
    private String imagemUrl;

    public ProdutoVitrineDTO() {
    }

    public ProdutoVitrineDTO(Long id, String nome, String descricao, String categoria,
            BigDecimal precoVenda, Integer quantidadeAtual, String imagemUrl) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.precoVenda = precoVenda;
        this.quantidadeAtual = quantidadeAtual;
        this.imagemUrl = imagemUrl;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public Integer getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public void setQuantidadeAtual(Integer quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }
}
