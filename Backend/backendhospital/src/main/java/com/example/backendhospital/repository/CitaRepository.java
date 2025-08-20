package com.example.backendhospital.repository;

import com.example.backendhospital.entity.Cita;
import com.example.backendhospital.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface CitaRepository extends JpaRepository<Cita, Integer> {
    List<Cita> findByMedicoAndFecha(Usuario medico, LocalDate fecha);
    List<Cita> findByPaciente(Usuario paciente);
    List<Cita> findByEspecialidad(String especialidad);
}
