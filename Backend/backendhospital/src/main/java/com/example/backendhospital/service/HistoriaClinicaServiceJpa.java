package com.example.backendhospital.service;

import com.example.backendhospital.entity.HistoriaClinica;
import com.example.backendhospital.entity.Usuario;
import com.example.backendhospital.repository.HistoriaClinicaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HistoriaClinicaServiceJpa implements HistoriaClinicaService {

    @Autowired
    private HistoriaClinicaRepository repository;

    @Override
    public HistoriaClinica crearHistoria(HistoriaClinica historia) {
        return repository.save(historia);
    }

    @Override
    public List<HistoriaClinica> obtenerPorPaciente(Usuario paciente) {
        return repository.findByPaciente(paciente);
    }

    @Override
    public Optional<HistoriaClinica> obtenerPorId(int id) {
        return repository.findById(id);
    }
}
