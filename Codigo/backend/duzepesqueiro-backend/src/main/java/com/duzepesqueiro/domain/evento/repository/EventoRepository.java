// Repositório para operações de banco de dados relacionadas a itens de estoque
// Interface de acesso a dados usando JPA
package com.duzepesqueiro.domain.evento.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.duzepesqueiro.domain.evento.model.EventoModel;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

@Repository
public interface EventoRepository extends JpaRepository<EventoModel, Long> {
    @Query("""
        SELECT e FROM EventoModel e
        WHERE (:title IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :title, '%')))
          AND (:date IS NULL OR e.date = :date)
          AND (:time IS NULL OR e.time = :time)
          AND (:capacity IS NULL OR e.totalCapacity = :capacity)
    """)
    List<EventoModel> filtrarEventos(
            @Param("title") String title,
            @Param("date") String date,
            @Param("time") String time,
            @Param("capacity") Integer capacity
    );
}
