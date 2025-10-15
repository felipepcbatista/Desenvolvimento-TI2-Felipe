package com.duzepesqueiro.domain.aluguel.model;

import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import com.duzepesqueiro.domain.cliente.model.Cliente;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "alugueis")
public class Rental {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "item_estoque_id", nullable = false)
    private ItemEstoque itemEstoque;

    @ManyToOne(optional = false)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(nullable = false)
    private ZonedDateTime dataHoraInicio;

    @Column(nullable = false)
    private ZonedDateTime dataHoraDevolucaoPrevista;

    private ZonedDateTime dataHoraDevolucaoReal; // null até finalizar

    @Column(nullable = false)
    private Integer duracaoEmHoras;

    @Column(nullable = false)
    private BigDecimal custoTotal;

    @Enumerated(EnumType.STRING)
    private CondicaoDevolucao condicaoDevolucao;

    // getters/setters
    public Long getId() {
        return id;
    }

    public ItemEstoque getItemEstoque() {
        return itemEstoque;
    }

    public void setItemEstoque(ItemEstoque itemEstoque) {
        this.itemEstoque = itemEstoque;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public ZonedDateTime getDataHoraDevolucaoPrevista() {
        return dataHoraDevolucaoPrevista;
    }

    public void setDataHoraDevolucaoPrevista(ZonedDateTime dataHoraDevolucaoPrevista) {
        this.dataHoraDevolucaoPrevista = dataHoraDevolucaoPrevista;
    }

    public ZonedDateTime getDataHoraDevolucaoReal() {
        return dataHoraDevolucaoReal;
    }

    public void setDataHoraDevolucaoReal(ZonedDateTime dataHoraDevolucaoReal) {
        this.dataHoraDevolucaoReal = dataHoraDevolucaoReal;
    }

    public Integer getDuracaoEmHoras() {
        return duracaoEmHoras;
    }

    public void setDuracaoEmHoras(Integer duracaoEmHoras) {
        this.duracaoEmHoras = duracaoEmHoras;
    }

    public BigDecimal getCustoTotal() {
        return custoTotal;
    }

    public void setCustoTotal(BigDecimal custoTotal) {
        this.custoTotal = custoTotal;
    }

    public CondicaoDevolucao getCondicaoDevolucao() {
        return condicaoDevolucao;
    }

    public void setCondicaoDevolucao(CondicaoDevolucao condicaoDevolucao) {
        this.condicaoDevolucao = condicaoDevolucao;
    }
}
