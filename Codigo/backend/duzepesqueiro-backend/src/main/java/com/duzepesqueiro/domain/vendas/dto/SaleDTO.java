package com.duzepesqueiro.domain.vendas.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

public class SaleDTO {
    private Long id;
    private Long clienteId;
    private String clienteNome;
    private ZonedDateTime dataHoraVenda;
    private BigDecimal valorTotal;
    private String metodoPagamento;
    private List<SaleItemDTO> itens;

    // Getters/Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public ZonedDateTime getDataHoraVenda() {
        return dataHoraVenda;
    }

    public void setDataHoraVenda(ZonedDateTime dataHoraVenda) {
        this.dataHoraVenda = dataHoraVenda;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public List<SaleItemDTO> getItens() {
        return itens;
    }

    public void setItens(List<SaleItemDTO> itens) {
        this.itens = itens;
    }
}
