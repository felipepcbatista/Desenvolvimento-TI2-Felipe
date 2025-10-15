package com.duzepesqueiro.domain.administrativo.dto;

import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import java.math.BigDecimal;

public class ItemEstoqueUpdateDTO {
    private String nome;
    private String descricao;
    private String categoria;
    private BigDecimal precoVenda;
    private BigDecimal precoAluguelPorHora;
    private String imagemUrl;

    public void applyUpdates(ItemEstoque item) {
        if (this.nome != null)
            item.setNome(this.nome);
        if (this.descricao != null)
            item.setDescricao(this.descricao);
        if (this.categoria != null)
            item.setCategoria(this.categoria);
        if (this.imagemUrl != null)
            item.setImagemUrl(this.imagemUrl);

        if (item.getPreco() != null) {
            if (this.precoVenda != null)
                item.getPreco().setVenda(this.precoVenda);
            if (this.precoAluguelPorHora != null)
                item.getPreco().setAluguelPorHora(this.precoAluguelPorHora);
        }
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

}
