package com.gymfit;

import org.springframework.data.jpa.repository.JpaRepository;

// Proporciona las operaciones para guardar y consultar cupones.
public interface CuponRepository extends JpaRepository<Cupon, Long> {

    // Comprueba si el código ya fue asignado a otro cupón.
    boolean existsByCodigo(String codigo);
}