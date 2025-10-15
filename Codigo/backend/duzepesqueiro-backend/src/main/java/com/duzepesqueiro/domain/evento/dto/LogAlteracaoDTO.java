package com.duzepesqueiro.domain.evento.dto;

import java.time.ZonedDateTime;

public class LogAlteracaoDTO {
    private String usuarioResponsavel;
    private ZonedDateTime dataAlteracao;
    private String descricao;

    public LogAlteracaoDTO() {
    }

    public LogAlteracaoDTO(String usuarioResponsavel, ZonedDateTime dataAlteracao, String descricao) {
        this.usuarioResponsavel = usuarioResponsavel;
        this.dataAlteracao = dataAlteracao;
        this.descricao = descricao;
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
