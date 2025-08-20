package com.example.backendhospital.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@Data
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "dni")
    private String dni;

    @Column(name = "contrasena") 
    private String contrasena;

    @Column(name = "rol")
    private String rol;

    @Column(name = "nombre_usuario")
    private String nombreUsuario;

}
