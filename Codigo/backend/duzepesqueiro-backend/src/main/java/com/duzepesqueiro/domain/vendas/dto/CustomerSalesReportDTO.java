package com.duzepesqueiro.domain.vendas.dto;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class CustomerSalesReportDTO {
    private Long clienteId;
    private BigDecimal totalGasto;
    private Long numeroDeTransacoes;
    private ZonedDateTime primeiraCompra;

    public CustomerSalesReportDTO(Long clienteId, BigDecimal totalGasto, Long numeroDeTransacoes,
            ZonedDateTime primeiraCompra) {
        this.clienteId = clienteId;
        this.totalGasto = totalGasto;
        this.numeroDeTransacoes = numeroDeTransacoes;
        this.primeiraCompra = primeiraCompra;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public BigDecimal getTotalGasto() {
        return totalGasto;
    }

    public Long getNumeroDeTransacoes() {
        return numeroDeTransacoes;
    }

    public ZonedDateTime getPrimeiraCompra() {
        return primeiraCompra;
    }
}
