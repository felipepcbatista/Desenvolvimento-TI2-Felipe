package com.duzepesqueiro.domain.evento.dto;

import jakarta.validation.constraints.NotBlank;

public class AtualizacaoStatusDTO {

    @NotBlank(message = "O campo 'novoStatus' não pode ser vazio.")
    private String novoStatus;

    public AtualizacaoStatusDTO() {
    }

    public AtualizacaoStatusDTO(String novoStatus) {
        this.novoStatus = novoStatus;
    }

    public String getNovoStatus() {
        return novoStatus;
    }

    public void setNovoStatus(String novoStatus) {
        this.novoStatus = novoStatus;
    }
}
