package com.duzepesqueiro.domain.vendas.repository;

import com.duzepesqueiro.domain.overview.dto.ReceitaPorCategoriaDTO;
import com.duzepesqueiro.domain.vendas.dto.TopProductDTO;
import com.duzepesqueiro.domain.vendas.model.SaleItem;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.ZonedDateTime;
import java.util.List;

@Repository
public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {

    @Query("SELECT new com.duzepesqueiro.domain.vendas.dto.TopProductDTO(" +
            "si.itemEstoque.nome, " +
            "SUM(si.precoUnitario * si.quantidade), " +
            "SUM(si.quantidade)) " +
            "FROM SaleItem si " +
            "WHERE si.sale.dataHoraVenda BETWEEN :inicio AND :fim " +
            "GROUP BY si.itemEstoque.id, si.itemEstoque.nome " +
            "ORDER BY SUM(si.precoUnitario * si.quantidade) DESC")
    List<TopProductDTO> findTopSellingProducts(@Param("inicio") ZonedDateTime inicio,
            @Param("fim") ZonedDateTime fim,
            Pageable pageable);

    @Query("SELECT new com.duzepesqueiro.domain.overview.dto.ReceitaPorCategoriaDTO(" +
            "si.itemEstoque.categoria, " +
            "SUM(si.precoUnitario * si.quantidade)) " +
            "FROM SaleItem si " +
            "WHERE si.sale.dataHoraVenda BETWEEN :inicio AND :fim " +
            "GROUP BY si.itemEstoque.categoria")
    List<ReceitaPorCategoriaDTO> findSalesRevenueByCategory(@Param("inicio") ZonedDateTime inicio,
            @Param("fim") ZonedDateTime fim);
}
