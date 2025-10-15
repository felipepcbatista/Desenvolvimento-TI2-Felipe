package com.duzepesqueiro.domain.evento.repository;

import com.duzepesqueiro.domain.evento.model.EventoModel;
import com.duzepesqueiro.domain.evento.model.StatusEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoRepository extends JpaRepository<EventoModel, Long>, JpaSpecificationExecutor<EventoModel> {
    List<EventoModel> findByNomeContainingIgnoreCase(String nome);

    List<EventoModel> findByCategoria(String categoria);

    List<EventoModel> findByStatus(StatusEvento status);

    long countByStatus(StatusEvento status);
}
