package com.duzepesqueiro.domain.administrativo.dto;

import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.administrativo.model.TipoProduto;
import com.duzepesqueiro.domain.administrativo.model.EstoqueEmbeddable;
import com.duzepesqueiro.domain.administrativo.model.PrecoEmbeddable;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ItemEstoqueCreateDTO {
    private String sku;
    private String nome;
    private String descricao;
    private String categoria;
    private TipoProduto tipo;
    private String fornecedor;
    private String localizacao;
    private Integer quantidadeInicial;
    private BigDecimal precoVenda;
    private BigDecimal precoAluguelPorHora;
    private String imagemUrl;

    public ItemEstoque toEntity() {
        ItemEstoque item = new ItemEstoque();
        item.setSku(this.sku);
        item.setNome(this.nome);
        item.setDescricao(this.descricao);
        item.setCategoria(this.categoria);
        item.setTipo(this.tipo);
        item.setFornecedor(this.fornecedor);
        item.setLocalizacao(this.localizacao);
        item.setImagemUrl(this.imagemUrl);
        item.setUltimaReposicao(LocalDate.now());

        // Estoque e preço embutidos
        EstoqueEmbeddable estoque = new EstoqueEmbeddable();
        estoque.setQuantidadeAtual(this.quantidadeInicial != null ? this.quantidadeInicial : 0);
        estoque.setLimiteMinimo(1);
        item.setEstoque(estoque);

        PrecoEmbeddable preco = new PrecoEmbeddable();
        preco.setVenda(this.precoVenda != null ? this.precoVenda : BigDecimal.ZERO);
        preco.setAluguelPorHora(this.precoAluguelPorHora != null ? this.precoAluguelPorHora : BigDecimal.ZERO);
        item.setPreco(preco);

        return item;
    }

    public String getSku() {
        return sku;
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

    public TipoProduto getTipo() {
        return tipo;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public Integer getQuantidadeInicial() {
        return quantidadeInicial;
    }

    public BigDecimal getPrecoVenda() {
        return precoVenda;
    }

    public BigDecimal getPrecoAluguelPorHora() {
        return precoAluguelPorHora;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setSku(String sku) {
        this.sku = sku;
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

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setQuantidadeInicial(Integer quantidadeInicial) {
        this.quantidadeInicial = quantidadeInicial;
    }

    public void setPrecoVenda(BigDecimal precoVenda) {
        this.precoVenda = precoVenda;
    }

    public void setPrecoAluguelPorHora(BigDecimal precoAluguelPorHora) {
        this.precoAluguelPorHora = precoAluguelPorHora;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

}
