package com.example.backendhospital.service;

import com.example.backendhospital.entity.Cita;
import java.util.List;

public interface CitaService {
    Cita reservarCita(Cita cita);
    List<Cita> citasPorPaciente(int idPaciente);
    List<Cita> citasPorMedico(int idMedico);
}
