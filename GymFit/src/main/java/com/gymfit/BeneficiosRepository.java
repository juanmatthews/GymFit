package com.gymfit;

import org.springframework.data.jpa.repository.JpaRepository;

// Proporciona las operaciones básicas para guardar y consultar beneficios.
public interface BeneficiosRepository
        extends JpaRepository<Beneficios, Long> {
}