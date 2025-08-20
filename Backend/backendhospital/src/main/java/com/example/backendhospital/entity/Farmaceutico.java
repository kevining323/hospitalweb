package com.example.backendhospital.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "farmaceuticos")
@Data
public class Farmaceutico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "id_usuario", unique = true)
    private Usuario usuario;

    @Column(length = 8, nullable = false, unique = true)
    private String dni;

    @Column(nullable = false)
    private String correo;

    @Column(nullable = false)
    private String telefono;

    @Column(nullable = false)
    private String nombres;

    @Column(nullable = false)
    private String apellidos;

    @Column(name = "codigo_farmacia", nullable = false, unique = true)
    private String codigoFarmacia;
}
