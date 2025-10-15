package com.duzepesqueiro.domain.aluguel.repository;

import com.duzepesqueiro.domain.aluguel.model.Rental;
import com.duzepesqueiro.domain.overview.dto.ReceitaPorCategoriaDTO;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.ZonedDateTime;
import java.util.List;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {

    // Aluguéis ativos (ainda não devolvidos)
    long countByDataHoraDevolucaoRealIsNull();

    // Aluguéis atrasados (ativos e com previsão no passado)
    @Query("SELECT COUNT(r) FROM Rental r " +
            "WHERE r.dataHoraDevolucaoReal IS NULL " +
            "AND r.dataHoraDevolucaoPrevista < :agora")
    long countAtrasados(@Param("agora") ZonedDateTime agora);

    @Query("SELECT r FROM Rental r WHERE r.dataHoraDevolucaoReal IS NULL ORDER BY r.dataHoraDevolucaoPrevista ASC")
    List<Rental> findAlugueisNaoFinalizados();

    @Query("SELECT r FROM Rental r " +
            "WHERE r.itemEstoque.id = :itemEstoqueId " +
            "AND r.dataHoraDevolucaoReal IS NULL " +
            "AND r.dataHoraInicio < :fimDoDia " +
            "AND r.dataHoraDevolucaoPrevista > :inicioDoDia")
    List<Rental> findAlugueisAtivosPorItemEData(@Param("itemEstoqueId") Long itemEstoqueId,
            @Param("inicioDoDia") ZonedDateTime inicioDoDia,
            @Param("fimDoDia") ZonedDateTime fimDoDia);

    @Query("SELECT COUNT(r) FROM Rental r " +
            "WHERE r.itemEstoque.id = :itemEstoqueId " +
            "AND r.dataHoraDevolucaoReal IS NULL " +
            "AND r.dataHoraInicio < :fim " +
            "AND r.dataHoraDevolucaoPrevista > :inicio")
    long countConflitosDeHorario(@Param("itemEstoqueId") Long itemEstoqueId,
            @Param("inicio") ZonedDateTime inicio,
            @Param("fim") ZonedDateTime fim);

    @Query("SELECT new com.duzepesqueiro.domain.overview.dto.ReceitaPorCategoriaDTO(" +
            "r.itemEstoque.categoria, " +
            "SUM(r.custoTotal)) " +
            "FROM Rental r " +
            "WHERE r.dataHoraDevolucaoReal IS NOT NULL " +
            "AND r.dataHoraDevolucaoReal BETWEEN :inicio AND :fim " +
            "GROUP BY r.itemEstoque.categoria")
    List<ReceitaPorCategoriaDTO> findRentalRevenueByCategory(@Param("inicio") ZonedDateTime inicio,
            @Param("fim") ZonedDateTime fim);

    List<com.duzepesqueiro.domain.aluguel.model.Rental> findByClienteIdOrderByDataHoraInicioDesc(Long clienteId);
}
