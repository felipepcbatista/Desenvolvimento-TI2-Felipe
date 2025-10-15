package com.duzepesqueiro.domain.evento.model;

import com.duzepesqueiro.domain.evento.listener.EventoEntityListener;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.ZonedDateTime;

@Entity
@Table(name = "eventos")
@EntityListeners(EventoEntityListener.class)
public class EventoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private String categoria;

    @Column(length = 2048)
    private String descricao;

    @Column(nullable = false)
    private String local;

    @Column(nullable = false)
    private ZonedDateTime dataHoraInicio;

    @Column(nullable = false)
    private ZonedDateTime dataHoraFim;

    private Integer capacidade;

    private BigDecimal precoInscricao;

    private String imagemUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusEvento status = StatusEvento.RASCUNHO;

    private String organizador;

    // ====== SNAPSHOTS TRANSIENTES (não persistem) ======
    @Transient
    private String _prevNome;
    @Transient
    private StatusEvento _prevStatus;
    @Transient
    private ZonedDateTime _prevDataHoraInicio;
    @Transient
    private ZonedDateTime _prevDataHoraFim;
    @Transient
    private String _prevCategoria;
    @Transient
    private String _prevLocal;
    @Transient
    private String _prevPrecoInscricao;
    @Transient
    private String _prevImagemUrl;
    @Transient
    private String _prevOrganizador;
    @Transient
    private Integer _prevCapacidade;
    @Transient
    private String _prevDescricao;

    // Getters/Setters padrão
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public ZonedDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(ZonedDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public ZonedDateTime getDataHoraFim() {
        return dataHoraFim;
    }

    public void setDataHoraFim(ZonedDateTime dataHoraFim) {
        this.dataHoraFim = dataHoraFim;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public BigDecimal getPrecoInscricao() {
        return precoInscricao;
    }

    public void setPrecoInscricao(BigDecimal precoInscricao) {
        this.precoInscricao = precoInscricao;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public StatusEvento getStatus() {
        return status;
    }

    public void setStatus(StatusEvento status) {
        this.status = status;
    }

    public String getOrganizador() {
        return organizador;
    }

    public void setOrganizador(String organizador) {
        this.organizador = organizador;
    }

    // Snapshots getters/setters
    public String get_prevNome() {
        return _prevNome;
    }

    public void set_prevNome(String v) {
        this._prevNome = v;
    }

    public StatusEvento get_prevStatus() {
        return _prevStatus;
    }

    public void set_prevStatus(StatusEvento v) {
        this._prevStatus = v;
    }

    public ZonedDateTime get_prevDataHoraInicio() {
        return _prevDataHoraInicio;
    }

    public void set_prevDataHoraInicio(ZonedDateTime v) {
        this._prevDataHoraInicio = v;
    }

    public ZonedDateTime get_prevDataHoraFim() {
        return _prevDataHoraFim;
    }

    public void set_prevDataHoraFim(ZonedDateTime v) {
        this._prevDataHoraFim = v;
    }

    public String get_prevCategoria() {
        return _prevCategoria;
    }

    public void set_prevCategoria(String v) {
        this._prevCategoria = v;
    }

    public String get_prevLocal() {
        return _prevLocal;
    }

    public void set_prevLocal(String v) {
        this._prevLocal = v;
    }

    public String get_prevPrecoInscricao() {
        return _prevPrecoInscricao;
    }

    public void set_prevPrecoInscricao(String v) {
        this._prevPrecoInscricao = v;
    }

    public String get_prevImagemUrl() {
        return _prevImagemUrl;
    }

    public void set_prevImagemUrl(String v) {
        this._prevImagemUrl = v;
    }

    public String get_prevOrganizador() {
        return _prevOrganizador;
    }

    public void set_prevOrganizador(String v) {
        this._prevOrganizador = v;
    }

    public Integer get_prevCapacidade() {
        return _prevCapacidade;
    }

    public void set_prevCapacidade(Integer v) {
        this._prevCapacidade = v;
    }

    public String get_prevDescricao() {
        return _prevDescricao;
    }

    public void set_prevDescricao(String v) {
        this._prevDescricao = v;
    }
}
