package com.duzepesqueiro.domain.evento.repository;

import com.duzepesqueiro.domain.evento.model.EventoInscricaoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoInscricaoRepository extends JpaRepository<EventoInscricaoModel, Long> {

    boolean existsByEventoIdAndClienteId(Long eventoId, Long clienteId);

    long countByEventoId(Long eventoId);

    List<com.duzepesqueiro.domain.evento.model.EventoInscricaoModel> findByClienteIdOrderByEventoDataHoraInicioDesc(
            Long clienteId);
}
