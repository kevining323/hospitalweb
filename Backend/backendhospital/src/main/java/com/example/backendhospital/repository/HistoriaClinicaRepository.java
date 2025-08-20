package com.example.backendhospital.repository;

import com.example.backendhospital.entity.HistoriaClinica;
import com.example.backendhospital.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoriaClinicaRepository extends JpaRepository<HistoriaClinica, Integer> {
    List<HistoriaClinica> findByPaciente(Usuario paciente);
}
