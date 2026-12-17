package com.gymfit;

import jakarta.persistence.*;
import java.time.LocalDate;

// Representa una promoción disponible en GymFit.
@Entity
public class Beneficios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 100)
    public String nombre;

    @Column(nullable = false, length = 100)
    public String proveedor;

    @Column(nullable = false, length = 40)
    public String categoria;

    @Column(nullable = false, length = 500)
    public String descripcion;

    @Column(nullable = false, length = 80)
    public String descuento;

    @Column(nullable = false, length = 500)
    public String condiciones;

    @Column(nullable = false)
    public LocalDate fechaVencimiento;

    @Column(nullable = false)
    public boolean activo = true;

    // JPA requiere un constructor vacío para cargar datos de la base.
    public Beneficios() {
    }
}