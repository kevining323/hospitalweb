package com.example.backendhospital.service;

import com.example.backendhospital.entity.HistoriaClinica;
import com.example.backendhospital.entity.Usuario;

import java.util.List;
import java.util.Optional;

public interface HistoriaClinicaService {
    HistoriaClinica crearHistoria(HistoriaClinica historia);
    List<HistoriaClinica> obtenerPorPaciente(Usuario paciente);
    Optional<HistoriaClinica> obtenerPorId(int id);
}
