package com.duzepesqueiro.domain.evento.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;

public interface EventoInscricaoRepository extends JpaRepository<EventoInscricaoModel, Long> {
}
