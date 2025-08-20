package com.example.backendhospital.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backendhospital.dto.MedicamentoDTO;
import com.example.backendhospital.entity.Medicamento;
import com.example.backendhospital.repository.MedicamentoRepository;

@Service
public class MedicamentoService {

    @Autowired
    private MedicamentoRepository medicamentoRepository;

    public String agregarMedicamento(MedicamentoDTO dto) {
        if (medicamentoRepository.findByNombre(dto.getNombre()).isPresent()) {
            return "Ya existe un medicamento con ese nombre 💊";
        }

        Medicamento medicamento = new Medicamento();
        medicamento.setNombre(dto.getNombre());
        medicamentoRepository.save(medicamento);
        return "Medicamento agregado correctamente 🥼✨";
    }
}
