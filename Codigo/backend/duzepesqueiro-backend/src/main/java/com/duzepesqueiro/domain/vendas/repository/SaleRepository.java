package com.duzepesqueiro.domain.vendas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duzepesqueiro.domain.vendas.model.Sale;

public interface SaleRepository extends JpaRepository<Sale, Long> {
}
