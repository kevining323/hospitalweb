package com.example.backendhospital.controller;

import com.example.backendhospital.dto.DisponibilidadDTO;
import com.example.backendhospital.entity.Disponibilidad;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.repository.DisponibilidadRepository;
import com.example.backendhospital.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/disponibilidad")
@RequiredArgsConstructor
public class DisponibilidadController {

    private final DisponibilidadRepository disponibilidadRepository;
    private final MedicoRepository medicoRepository;

    @PostMapping("/crear")
    public ResponseEntity<?> crearDisponibilidad(@RequestBody DisponibilidadDTO dto) {
        Medico medico = medicoRepository.findById(dto.getIdMedico())
            .orElseThrow(() -> new RuntimeException("Médico no encontrado"));

        Disponibilidad disponibilidad = new Disponibilidad();
        disponibilidad.setFecha(dto.getFecha());
        disponibilidad.setHora(dto.getHora());
        disponibilidad.setMedico(medico);
        disponibilidad.setEstado(Disponibilidad.Estado.DISPONIBLE);

        return ResponseEntity.ok(disponibilidadRepository.save(disponibilidad));
    }

    @GetMapping("/medico/{idMedico}")
    public ResponseEntity<List<Disponibilidad>> listarPorMedico(@PathVariable Long idMedico) {
        return ResponseEntity.ok(disponibilidadRepository.findByMedicoId(idMedico));
    }

    @GetMapping("/medico/{idMedico}/fecha/{fecha}")
    public ResponseEntity<List<Disponibilidad>> listarPorMedicoYFecha(@PathVariable Long idMedico, @PathVariable String fecha) {
        return ResponseEntity.ok(
            disponibilidadRepository.findByFechaAndMedicoId(LocalDate.parse(fecha), idMedico)
        );
    }
}
