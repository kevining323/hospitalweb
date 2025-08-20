package com.example.backendhospital.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.backendhospital.dto.RecetaDTO;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.entity.Paciente;
import com.example.backendhospital.entity.Receta;
import com.example.backendhospital.repository.MedicoRepository;
import com.example.backendhospital.repository.PacienteRepository;
import com.example.backendhospital.repository.RecetaRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/recetas")
@RequiredArgsConstructor
public class RecetaController {

    private final RecetaRepository recetaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;

    @PostMapping("/emitir")
    public ResponseEntity<?> emitirReceta(@RequestBody RecetaDTO dto) {
        Paciente paciente = pacienteRepository.findById(dto.getIdPaciente())
                .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));
        Medico medico = medicoRepository.findById(dto.getIdMedico())
                .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        Receta receta = new Receta();
        receta.setPaciente(paciente);
        receta.setMedico(medico);
        receta.setMedicamento(dto.getMedicamento());
        receta.setIndicaciones(dto.getIndicaciones());

        return ResponseEntity.ok(recetaRepository.save(receta));
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<?> listarRecetasPorPaciente(@PathVariable Long idPaciente) {
        return ResponseEntity.ok(recetaRepository.findByPacienteId(idPaciente));
    }
}

