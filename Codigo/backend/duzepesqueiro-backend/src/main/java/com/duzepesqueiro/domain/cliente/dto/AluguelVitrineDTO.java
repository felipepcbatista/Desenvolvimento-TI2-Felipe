package com.duzepesqueiro.domain.cliente.dto;

import java.math.BigDecimal;

public class AluguelVitrineDTO {
    private Long id;
    private String nome;
    private String descricao;
    private String categoria;
    private BigDecimal precoAluguelPorHora;
    private Integer quantidadeDisponivel;
    private String imagemUrl;

    public AluguelVitrineDTO() {
    }

    public AluguelVitrineDTO(Long id, String nome, String descricao, String categoria,
            BigDecimal precoAluguelPorHora, Integer quantidadeDisponivel, String imagemUrl) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.categoria = categoria;
        this.precoAluguelPorHora = precoAluguelPorHora;
        this.quantidadeDisponivel = quantidadeDisponivel;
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

    public BigDecimal getPrecoAluguelPorHora() {
        return precoAluguelPorHora;
    }

    public Integer getQuantidadeDisponivel() {
        return quantidadeDisponivel;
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

    public void setPrecoAluguelPorHora(BigDecimal precoAluguelPorHora) {
        this.precoAluguelPorHora = precoAluguelPorHora;
    }

    public void setQuantidadeDisponivel(Integer quantidadeDisponivel) {
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }
}
