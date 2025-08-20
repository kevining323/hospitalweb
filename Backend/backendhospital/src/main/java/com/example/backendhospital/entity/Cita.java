package com.example.backendhospital.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@Table(name = "citas")
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String especialidad;

    @ManyToOne
    @JoinColumn(name = "id_paciente")
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "id_medico")
    private Medico medico;

    
    @Column(nullable = false)
    private LocalDate fecha;

    @Column(nullable = false)
    private LocalTime hora;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado")
    private EstadoCita estado; // EJEMPLO: PENDIENTE, ATENDIDA, CANCELADA

    public enum EstadoCita {
        RESERVADA,
        ATENDIDA,
        CANCELADA
    }

    @ManyToOne
    @JoinColumn(name = "id_disponibilidad", nullable = false)
    private Disponibilidad disponibilidad;
}
