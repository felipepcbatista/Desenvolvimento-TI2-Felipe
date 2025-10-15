// Repositório para operações de banco de dados relacionadas a itens de estoque
// Interface de acesso a dados usando JPA
package com.duzepesqueiro.domain.aluguel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duzepesqueiro.domain.aluguel.model.RentalItem;

public interface RentalItemRepository extends JpaRepository<RentalItem, Long> {
}
