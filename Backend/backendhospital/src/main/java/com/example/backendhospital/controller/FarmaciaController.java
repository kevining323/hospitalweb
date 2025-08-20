package com.example.backendhospital.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.backendhospital.dto.DispensadoDTO;
import com.example.backendhospital.dto.InventarioDTO;
import com.example.backendhospital.service.FarmaciaService;

@RestController
@RequestMapping("/api/farmacia")
public class FarmaciaController {

    @Autowired
    private FarmaciaService farmaciaService;

    // 🎯 Endpoint para despachar medicamento
    @PostMapping("/despachar")
    public ResponseEntity<String> despacharMedicamento(@RequestBody DispensadoDTO dto) {
        farmaciaService.despacharMedicamento(dto);
        return ResponseEntity.ok("Medicamento despachado correctamente 💊✨");
    }


    @PostMapping("/agregar-stock")
    public ResponseEntity<String> agregarOActualizarStock(@RequestBody InventarioDTO dto) {
        String respuesta = farmaciaService.agregarOActualizarStock(dto);
        return ResponseEntity.ok(respuesta);
    }


}