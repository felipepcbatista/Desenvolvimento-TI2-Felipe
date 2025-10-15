package com.duzepesqueiro.domain.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duzepesqueiro.domain.vendas.model.SaleItem;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
}
