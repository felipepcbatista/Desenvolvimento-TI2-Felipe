package com.duzepesqueiro.domain.administrativo.dto;

import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.administrativo.model.TipoProduto;
import java.time.LocalDate;
import java.math.BigDecimal;

public class ItemEstoqueDTO {
    private Long id;
    private String sku;
    private String nome;
    private String descricao;
    private String categoria;
    private TipoProduto tipo;
    private String fornecedor;
    private String localizacao;
    private Integer quantidadeAtual;
    private BigDecimal precoVenda;
    private BigDecimal precoAluguelPorHora;
    private String imagemUrl;
    private LocalDate ultimaReposicao;
    private String status;

    public static ItemEstoqueDTO fromEntity(ItemEstoque item) {
        ItemEstoqueDTO dto = new ItemEstoqueDTO();
        dto.id = item.getId();
        dto.sku = item.getSku();
        dto.nome = item.getNome();
        dto.descricao = item.getDescricao();
        dto.categoria = item.getCategoria();
        dto.tipo = item.getTipo();
        dto.fornecedor = item.getFornecedor();
        dto.localizacao = item.getLocalizacao();
        dto.quantidadeAtual = (item.getEstoque() != null) ? item.getEstoque().getQuantidadeAtual() : 0;
        dto.precoVenda = (item.getPreco() != null) ? item.getPreco().getVenda() : BigDecimal.ZERO;
        dto.precoAluguelPorHora = (item.getPreco() != null) ? item.getPreco().getAluguelPorHora() : BigDecimal.ZERO;
        dto.imagemUrl = item.getImagemUrl();
        dto.ultimaReposicao = item.getUltimaReposicao();
        dto.status = (item.getStatus() != null) ? item.getStatus().name() : "DESCONHECIDO";
        return dto;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public TipoProduto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public Integer getQuantidadeAtual() {
        return quantidadeAtual;
    }

    public void setQuantidadeAtual(Integer quantidadeAtual) {
        this.quantidadeAtual = quantidadeAtual;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public BigDecimal getPrecoAluguelPorHora() {
        return precoAluguelPorHora;
    }

    public void setPrecoAluguelPorHora(BigDecimal precoAluguelPorHora) {
        this.precoAluguelPorHora = precoAluguelPorHora;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public LocalDate getUltimaReposicao() {
        return ultimaReposicao;
    }

    public void setUltimaReposicao(LocalDate ultimaReposicao) {
        this.ultimaReposicao = ultimaReposicao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
