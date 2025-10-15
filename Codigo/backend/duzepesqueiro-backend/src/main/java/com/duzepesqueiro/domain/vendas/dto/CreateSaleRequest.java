package com.duzepesqueiro.domain.vendas.dto;

import java.util.List;

public class CreateSaleRequest {
    private Long clienteId; // opcional
    private String metodoPagamento; // DINHEIRO, CARTAO_CREDITO, CARTAO_DEBITO, PIX
    private List<SaleItemRequest> itens;

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public String getMetodoPagamento() {
        return metodoPagamento;
    }

    public void setMetodoPagamento(String metodoPagamento) {
        this.metodoPagamento = metodoPagamento;
    }

    public List<SaleItemRequest> getItens() {
        return itens;
    }

    public void setItens(List<SaleItemRequest> itens) {
        this.itens = itens;
    }

    public static class SaleItemRequest {
        private Long itemEstoqueId;
        private Integer quantidade;

        public Long getItemEstoqueId() {
            return itemEstoqueId;
        }

        public void setItemEstoqueId(Long itemEstoqueId) {
            this.itemEstoqueId = itemEstoqueId;
        }

        public Integer getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(Integer quantidade) {
            this.quantidade = quantidade;
        }
    }
}
