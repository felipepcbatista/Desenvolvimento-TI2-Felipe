package com.duzepesqueiro.domain.administrativo.repository;

import com.duzepesqueiro.domain.administrativo.dto.HeatmapItemDTO;
import com.duzepesqueiro.domain.administrativo.model.ItemEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.duzepesqueiro.domain.administrativo.model.TipoProduto;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ItemEstoqueRepository extends JpaRepository<ItemEstoque, Long>, JpaSpecificationExecutor<ItemEstoque> {

    List<ItemEstoque> findByNomeContainingIgnoreCase(String nome);

    @Query("SELECT SUM(i.preco.custo * i.estoque.quantidadeAtual) FROM ItemEstoque i")
    BigDecimal getTotalInventoryValue();

    @Query("SELECT COUNT(i) FROM ItemEstoque i WHERE i.estoque.quantidadeAtual <= i.estoque.limiteMinimo")
    Long countLowStockItems();

    @Query("SELECT new com.duzepesqueiro.domain.administrativo.dto.HeatmapItemDTO(i.categoria, i.localizacao, COUNT(i), SUM(CASE WHEN i.estoque.quantidadeAtual <= i.estoque.limiteMinimo THEN 1 ELSE 0 END)) FROM ItemEstoque i GROUP BY i.categoria, i.localizacao")
    List<HeatmapItemDTO> getHeatmapData();

    @Query("SELECT i FROM ItemEstoque i WHERE i.estoque.quantidadeAtual <= i.estoque.limiteMinimo AND i.estoque.quantidadeAtual > 0")
    List<ItemEstoque> findItensParaReposicao();

    long countByTipoIn(List<TipoProduto> tipos);
}