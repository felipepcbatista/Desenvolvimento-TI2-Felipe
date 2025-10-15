package com.duzepesqueiro.domain.evento.dto;

import com.duzepesqueiro.domain.evento.model.EventoModel;
import com.duzepesqueiro.domain.evento.model.StatusEvento;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public class EventoDTO {

    private Long id;
    private String nome;
    private String categoria;
    private String descricao;
    private String local;
    private ZonedDateTime dataHoraInicio;
    private ZonedDateTime dataHoraFim;
    private Integer capacidade;
    private BigDecimal precoInscricao;
    private String imagemUrl;
    private StatusEvento status; // será RASCUNHO na criação
    private String organizador;

    public EventoDTO() {
    }

    // Getters/Setters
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

    // Mapper
    public static EventoDTO fromEntity(EventoModel e) {
        EventoDTO dto = new EventoDTO();
        dto.setId(e.getId());
        dto.setNome(e.getNome());
        dto.setCategoria(e.getCategoria());
        dto.setDescricao(e.getDescricao());
        dto.setLocal(e.getLocal());
        dto.setDataHoraInicio(e.getDataHoraInicio());
        dto.setDataHoraFim(e.getDataHoraFim());
        dto.setCapacidade(e.getCapacidade());
        dto.setPrecoInscricao(e.getPrecoInscricao());
        dto.setImagemUrl(e.getImagemUrl());
        dto.setStatus(e.getStatus());
        dto.setOrganizador(e.getOrganizador());
        return dto;
    }

    public EventoModel toEntity() {
        EventoModel e = new EventoModel();
        e.setId(this.id);
        e.setNome(this.nome);
        e.setCategoria(this.categoria);
        e.setDescricao(this.descricao);
        e.setLocal(this.local);
        e.setDataHoraInicio(this.dataHoraInicio);
        e.setDataHoraFim(this.dataHoraFim);
        e.setCapacidade(this.capacidade);
        e.setPrecoInscricao(this.precoInscricao);
        e.setImagemUrl(this.imagemUrl);
        e.setStatus(this.status != null ? this.status : StatusEvento.RASCUNHO);
        e.setOrganizador(this.organizador);
        return e;
    }
}
