package com.duzepesqueiro.domain.vendas.repository;

import com.duzepesqueiro.domain.vendas.model.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.duzepesqueiro.domain.vendas.dto.CustomerSalesReportDTO;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {

    @Query("SELECT COALESCE(SUM(s.valorTotal), 0) FROM Sale s " +
            "WHERE s.dataHoraVenda BETWEEN :inicio AND :fim")
    BigDecimal findTotalRevenueBetween(@Param("inicio") ZonedDateTime inicio,
            @Param("fim") ZonedDateTime fim);

    long countByDataHoraVendaBetween(ZonedDateTime inicio, ZonedDateTime fim);

    @Query("SELECT new com.duzepesqueiro.domain.vendas.dto.CustomerSalesReportDTO(" +
            "s.cliente.id, " +
            "SUM(s.valorTotal), " +
            "COUNT(s), " +
            "MIN(s.dataHoraVenda)) " +
            "FROM Sale s " +
            "WHERE s.cliente IS NOT NULL AND s.dataHoraVenda BETWEEN :inicio AND :fim " +
            "GROUP BY s.cliente.id")
    java.util.List<CustomerSalesReportDTO> getCustomerSalesReport(@Param("inicio") java.time.ZonedDateTime inicio,
            @Param("fim") java.time.ZonedDateTime fim);

    List<com.duzepesqueiro.domain.vendas.model.Sale> findByClienteIdOrderByDataHoraVendaDesc(Long clienteId);
}
