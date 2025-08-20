package com.example.backendhospital.controller;

import com.example.backendhospital.entity.HistoriaClinica;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import com.example.backendhospital.repository.PacienteRepository;
import com.example.backendhospital.repository.HistoriaClinicaRepository;
import com.example.backendhospital.repository.MedicoRepository;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.entity.Paciente;
import com.example.backendhospital.dto.HistoriaClinicaDTO;

import java.time.LocalDate;




@RestController
@RequestMapping("/api/historia-clinica")
@RequiredArgsConstructor
public class HistoriaClinicaController {

    private final HistoriaClinicaRepository historiaClinicaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarHistoria(@RequestBody HistoriaClinicaDTO dto) {
        Paciente paciente = pacienteRepository.findByDni(dto.getDniPaciente())
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Medico medico = medicoRepository.findById(dto.getIdMedico())
            .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        HistoriaClinica historia = new HistoriaClinica();
        historia.setPaciente(paciente);
        historia.setMedico(medico);
        historia.setFecha(LocalDate.now());
        historia.setDiagnostico(dto.getDiagnostico());
        historia.setNotas(dto.getNotas());

        return ResponseEntity.ok(historiaClinicaRepository.save(historia));
    }
}
