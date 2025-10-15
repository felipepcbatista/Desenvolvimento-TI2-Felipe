package com.duzepesqueiro.domain.aluguel.dto;

import com.duzepesqueiro.domain.aluguel.model.CondicaoDevolucao;
import com.duzepesqueiro.domain.aluguel.model.Rental;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class RentalDTO {
    private Long id;
    private Long itemEstoqueId;
    private String itemSku;
    private String itemNome;
    private Long clienteId;
    private String clienteNome;
    private ZonedDateTime dataHoraInicio;
    private ZonedDateTime dataHoraDevolucaoPrevista;
    private ZonedDateTime dataHoraDevolucaoReal;
    private Integer duracaoEmHoras;
    private BigDecimal custoTotal;
    private CondicaoDevolucao condicaoDevolucao;
    private String status;

    public static RentalDTO fromEntity(Rental r) {
        RentalDTO dto = new RentalDTO();
        dto.id = r.getId();
        dto.itemEstoqueId = r.getItemEstoque() != null ? r.getItemEstoque().getId() : null;
        dto.itemSku = (r.getItemEstoque() != null) ? r.getItemEstoque().getSku() : null;
        dto.itemNome = (r.getItemEstoque() != null) ? r.getItemEstoque().getNome() : null;
        dto.clienteId = r.getCliente() != null ? r.getCliente().getId() : null;
        dto.clienteNome = (r.getCliente() != null) ? r.getCliente().getNome() : null;
        dto.dataHoraInicio = r.getDataHoraInicio();
        dto.dataHoraDevolucaoPrevista = r.getDataHoraDevolucaoPrevista();
        dto.dataHoraDevolucaoReal = r.getDataHoraDevolucaoReal();
        dto.duracaoEmHoras = r.getDuracaoEmHoras();
        dto.custoTotal = r.getCustoTotal();
        dto.condicaoDevolucao = r.getCondicaoDevolucao();
        return dto;
    }

    // getters/setters
    public Long getId() {
        return id;
    }

    public Long getItemEstoqueId() {
        return itemEstoqueId;
    }

    public String getItemSku() {
        return itemSku;
    }

    public String getItemNome() {
        return itemNome;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public ZonedDateTime getDataHoraDevolucaoPrevista() {
        return dataHoraDevolucaoPrevista;
    }

    public ZonedDateTime getDataHoraDevolucaoReal() {
        return dataHoraDevolucaoReal;
    }

    public Integer getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public BigDecimal getCustoTotal() {
        return custoTotal;
    }

    public CondicaoDevolucao getCondicaoDevolucao() {
        return condicaoDevolucao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setItemEstoqueId(Long itemEstoqueId) {
        this.itemEstoqueId = itemEstoqueId;
    }

    public void setItemSku(String itemSku) {
        this.itemSku = itemSku;
    }

    public void setItemNome(String itemNome) {
        this.itemNome = itemNome;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public void setDataHoraDevolucaoPrevista(ZonedDateTime dataHoraDevolucaoPrevista) {
        this.dataHoraDevolucaoPrevista = dataHoraDevolucaoPrevista;
    }

    public void setDataHoraDevolucaoReal(ZonedDateTime dataHoraDevolucaoReal) {
        this.dataHoraDevolucaoReal = dataHoraDevolucaoReal;
    }

    public void setDuracaoEmHoras(Integer duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }

    public void setCustoTotal(BigDecimal custoTotal) {
        this.custoTotal = custoTotal;
    }

    public void setCondicaoDevolucao(CondicaoDevolucao condicaoDevolucao) {
        this.condicaoDevolucao = condicaoDevolucao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
