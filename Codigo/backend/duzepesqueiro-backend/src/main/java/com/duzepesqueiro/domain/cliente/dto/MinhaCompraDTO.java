package com.duzepesqueiro.domain.cliente.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

public class MinhaCompraDTO {
    private Long idVenda;
    private ZonedDateTime dataCompra;
    private BigDecimal valorTotal;
    private List<String> itens;

    public MinhaCompraDTO() {
    }

    public MinhaCompraDTO(Long idVenda, ZonedDateTime dataCompra, BigDecimal valorTotal, List<String> itens) {
        this.idVenda = idVenda;
        this.dataCompra = dataCompra;
        this.valorTotal = valorTotal;
        this.itens = itens;
    }

    public Long getIdVenda() {
        return idVenda;
    }

    public ZonedDateTime getDataCompra() {
        return dataCompra;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public List<String> getItens() {
        return itens;
    }

    public void setIdVenda(Long idVenda) {
        this.idVenda = idVenda;
    }

    public void setDataCompra(ZonedDateTime dataCompra) {
        this.dataCompra = dataCompra;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public void setItens(List<String> itens) {
        this.itens = itens;
    }
}
