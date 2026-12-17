package com.gymfit;

import jakarta.persistence.*;
import java.time.LocalDate;

// Representa un cupón generado para una promoción.
@Entity
public class Cupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    // Código que se mostrará al solicitar el cupón.
    @Column(nullable = false, unique = true, length = 20)
    public String codigo;

    // Promoción a la que pertenece este cupón.
    @ManyToOne(optional = false)
    @JoinColumn(name = "beneficio_id", nullable = false)
    public Beneficios beneficio;

    // Fechas para controlar la vigencia del cupón.
    @Column(nullable = false)
    public LocalDate fechaEmision;

    @Column(nullable = false)
    public LocalDate fechaVencimiento;

    // Indica si el cupón ya fue utilizado.
    @Column(nullable = false)
    public boolean utilizado = false;

    // JPA necesita este constructor para cargar cupones de la base de datos.
    public Cupon() {
    }
}