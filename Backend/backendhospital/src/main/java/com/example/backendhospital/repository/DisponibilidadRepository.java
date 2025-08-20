package com.example.backendhospital.repository;

import com.example.backendhospital.entity.Disponibilidad;
import com.example.backendhospital.entity.Disponibilidad.Estado;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface DisponibilidadRepository extends JpaRepository<Disponibilidad, Long> {
    
    // ✅ Para obtener TODAS las disponibilidades de un médico
    List<Disponibilidad> findByMedicoId(Long idMedico);

    // ✅ Para obtener disponibilidad por fecha y médico
    List<Disponibilidad> findByFechaAndMedicoId(LocalDate fecha, Long idMedico);

    // ✅ (Opcional) Si quieres una específica por fecha, hora y estado
    Optional<Disponibilidad> findByMedicoIdAndFechaAndHoraAndEstado(
        Long medicoId, LocalDate fecha, LocalTime hora, Estado estado
    );
}
