package com.duzepesqueiro.domain.aluguel.dto;

public class CreateRentalRequest {
    private Long itemEstoqueId;
    private Long clienteId;
    private Integer duracaoEmHoras;

    public Long getItemEstoqueId() {
        return itemEstoqueId;
    }

    public void setItemEstoqueId(Long itemEstoqueId) {
        this.itemEstoqueId = itemEstoqueId;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Integer getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public void setDuracaoEmHoras(Integer duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }
}
