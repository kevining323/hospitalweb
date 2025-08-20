package com.example.backendhospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backendhospital.dto.MedicamentoDTO;
import com.example.backendhospital.service.MedicamentoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    @Autowired
    private MedicamentoService medicamentoService;

    
    
    @PostMapping
    public ResponseEntity<String> agregarMedicamento(@RequestBody MedicamentoDTO dto) {
        String mensaje = medicamentoService.agregarMedicamento(dto);
        return ResponseEntity.ok(mensaje);
    }
}

