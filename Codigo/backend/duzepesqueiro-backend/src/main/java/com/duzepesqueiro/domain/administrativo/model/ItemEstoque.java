package com.duzepesqueiro.domain.administrativo.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "itens_estoque")
public class ItemEstoque {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusItemEstoque status = StatusItemEstoque.DISPONIVEL;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String sku;

    @Column(nullable = false)
    private String nome;

    @Column(length = 1024)
    private String descricao;

    private String categoria;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoProduto tipo;

    private String fornecedor;
    private String localizacao;

    @Embedded
    private EstoqueEmbeddable estoque;

    @Embedded
    private PrecoEmbeddable preco;

    private String imagemUrl;

    private LocalDate ultimaReposicao;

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

    public EstoqueEmbeddable getEstoque() {
        return estoque;
    }

    public void setEstoque(EstoqueEmbeddable estoque) {
        this.estoque = estoque;
    }

    public PrecoEmbeddable getPreco() {
        return preco;
    }

    public void setPreco(PrecoEmbeddable preco) {
        this.preco = preco;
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

    public StatusItemEstoque getStatus() {
        return status;
    }

    public void setStatus(StatusItemEstoque status) {
        this.status = status;
    }
}
