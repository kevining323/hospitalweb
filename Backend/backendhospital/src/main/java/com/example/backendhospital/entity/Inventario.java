package com.example.backendhospital.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "inventario")
public class Inventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "medicamento_id")
    private Medicamento medicamento;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "cantidad_minima", nullable = false)
    private int cantidadMinima;

}
