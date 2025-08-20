package com.example.backendhospital.controller;

import com.example.backendhospital.entity.Cita;
import com.example.backendhospital.entity.Disponibilidad;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.entity.Paciente;
import com.example.backendhospital.repository.CitaRepository;
import com.example.backendhospital.repository.DisponibilidadRepository;
import com.example.backendhospital.repository.MedicoRepository;
import com.example.backendhospital.dto.CitaDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.backendhospital.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaRepository citaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;
    private final DisponibilidadRepository disponibilidadRepository;

    @PostMapping("/reservar")
    public ResponseEntity<?> reservarCita(@RequestBody CitaDTO dto) {
        // Buscar paciente y médico
        Paciente paciente = pacienteRepository.findById(dto.getIdPaciente())
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Medico medico = medicoRepository.findById(dto.getIdMedico())
            .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        // Buscar disponibilidad con los datos exactos
        Disponibilidad disponibilidad = disponibilidadRepository
            .findByMedicoIdAndFechaAndHoraAndEstado(
                dto.getIdMedico(),
                dto.getFecha(),
                dto.getHora(),
                Disponibilidad.Estado.DISPONIBLE
            )
            .orElseThrow(() -> new RuntimeException("No hay disponibilidad en esa fecha y hora"));

        // Cambiar estado a RESERVADA
        disponibilidad.setEstado(Disponibilidad.Estado.RESERVADA);
        disponibilidadRepository.save(disponibilidad);

        // Crear la cita
        Cita cita = new Cita();
        cita.setFecha(dto.getFecha());
        cita.setHora(dto.getHora());
        cita.setEstado(Cita.EstadoCita.valueOf("RESERVADA"));
        cita.setEspecialidad(medico.getEspecialidad());
        cita.setMedico(medico);
        cita.setPaciente(paciente);
        cita.setDisponibilidad(disponibilidad);
        
        // Asocia la disponibilidad (si tienes ese campo en la entidad Cita)
        // cita.setDisponibilidad(disponibilidad); // Descomenta si lo usas

        return ResponseEntity.ok(citaRepository.save(cita));
    }


}

