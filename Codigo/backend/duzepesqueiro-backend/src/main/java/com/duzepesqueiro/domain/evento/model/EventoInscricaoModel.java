package com.duzepesqueiro.domain.evento.model;

import com.duzepesqueiro.domain.cliente.model.Cliente;
import jakarta.persistence.*;
import java.time.ZonedDateTime;

@Entity
@Table(name = "eventos_inscricoes", uniqueConstraints = @UniqueConstraint(columnNames = { "evento_id", "cliente_id" }))
public class EventoInscricaoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id", nullable = false)
    private EventoModel evento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @Column(name = "data_inscricao", nullable = false)
    private ZonedDateTime dataInscricao = ZonedDateTime.now();

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public EventoModel getEvento() {
        return evento;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public ZonedDateTime getDataInscricao() {
        return dataInscricao;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setEvento(EventoModel evento) {
        this.evento = evento;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public void setDataInscricao(ZonedDateTime dataInscricao) {
        this.dataInscricao = dataInscricao;
    }
}
