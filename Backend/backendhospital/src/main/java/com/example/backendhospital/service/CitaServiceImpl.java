package com.example.backendhospital.service;

import com.example.backendhospital.entity.Cita;
import com.example.backendhospital.entity.Usuario;
import com.example.backendhospital.repository.CitaRepository;
import com.example.backendhospital.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public Cita reservarCita(Cita cita) {
        return citaRepository.save(cita);
    }

    @Override
    public List<Cita> citasPorPaciente(int idPaciente) {
        Optional<Usuario> paciente = usuarioRepository.findById(idPaciente);
        return paciente.map(citaRepository::findByPaciente).orElse(List.of());
    }

    @Override
    public List<Cita> citasPorMedico(int idMedico) {
        Optional<Usuario> medico = usuarioRepository.findById(idMedico);
        return medico.map(m -> citaRepository.findByMedicoAndFecha(m, null)).orElse(List.of());
    }
}
