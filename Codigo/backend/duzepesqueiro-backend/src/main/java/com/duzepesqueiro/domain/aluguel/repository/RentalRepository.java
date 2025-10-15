package com.duzepesqueiro.domain.aluguel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.duzepesqueiro.domain.aluguel.model.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
}
