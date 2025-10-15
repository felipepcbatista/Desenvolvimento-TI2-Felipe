package com.duzepesqueiro.domain.evento.repository;

import com.duzepesqueiro.domain.evento.model.LogAlteracaoEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LogAlteracaoEventoRepository extends JpaRepository<LogAlteracaoEvento, Long> {
    List<LogAlteracaoEvento> findByEventoIdOrderByDataAlteracaoDesc(Long eventoId);
}
