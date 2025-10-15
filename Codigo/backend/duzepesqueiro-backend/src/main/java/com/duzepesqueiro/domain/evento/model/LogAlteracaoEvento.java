package com.duzepesqueiro.domain.evento.model;

import jakarta.persistence.*;
import java.time.ZonedDateTime;

@Entity
@Table(name = "eventos_logs")
public class LogAlteracaoEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "evento_id", nullable = false)
    private EventoModel evento;

    @Column(nullable = false)
    private String usuarioResponsavel; // e-mail/username do admin

    @Column(nullable = false)
    private ZonedDateTime dataAlteracao;

    @Column(nullable = false, length = 1024)
    private String descricao;

    public LogAlteracaoEvento() {
    }

    public LogAlteracaoEvento(EventoModel evento, String usuarioResponsavel, ZonedDateTime dataAlteracao,
            String descricao) {
        this.evento = evento;
        this.usuarioResponsavel = usuarioResponsavel;
        this.dataAlteracao = dataAlteracao;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public EventoModel getEvento() {
        return evento;
    }

    public void setEvento(EventoModel evento) {
        this.evento = evento;
    }

    public String getUsuarioResponsavel() {
        return usuarioResponsavel;
    }

    public void setUsuarioResponsavel(String usuarioResponsavel) {
        this.usuarioResponsavel = usuarioResponsavel;
    }

    public ZonedDateTime getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(ZonedDateTime dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
