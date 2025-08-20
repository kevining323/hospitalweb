package com.example.backendhospital.service;

import com.example.backendhospital.dto.RegistroMedicoDTO;
import com.example.backendhospital.dto.RegistroPacienteDTO;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.entity.Paciente;
import com.example.backendhospital.entity.Usuario;
import com.example.backendhospital.repository.MedicoRepository;
import com.example.backendhospital.repository.PacienteRepository;
import com.example.backendhospital.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    @Override
    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    @Override
    public Optional<Usuario> login(String dni, String contrasena) {
        return usuarioRepository.findByDniAndContrasena(dni, contrasena);
    }

    @Override
    public Optional<Usuario> obtenerUsuarioPorDni(String dni) {
        return usuarioRepository.findByDni(dni);
    }

    @Override
    public List<Usuario> listarUsuariosPorRol(String rol) {
        return usuarioRepository.findByRol(rol);
    }

    @Override
    public Paciente registrarPaciente(RegistroPacienteDTO dto) {
        // 1. Crear y guardar el usuario
        Usuario usuario = new Usuario();
        usuario.setDni(dto.getDni());
        usuario.setContrasena(dto.getContrasena());
        usuario.setRol("paciente"); // debe coincidir con el ENUM de tu tabla usuarios
        usuario.setNombreUsuario(dto.getNombres() + " " + dto.getApellidos());
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        // 2. Asociar el paciente con el usuario creado
        Paciente paciente = new Paciente();
        paciente.setUsuario(usuarioGuardado);
        paciente.setDni(dto.getDni());
        paciente.setCorreo(dto.getCorreo());
        paciente.setTelefono(dto.getTelefono());
        paciente.setNombres(dto.getNombres());
        paciente.setApellidos(dto.getApellidos());
        paciente.setSeguro(Paciente.TipoSeguro.valueOf(dto.getSeguro().toUpperCase()));

        return pacienteRepository.save(paciente);
    }



    @Override
    public Medico registrarMedico(RegistroMedicoDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setDni(dto.getDni());
        usuario.setContrasena(dto.getContrasena());
        usuario.setRol("medico");
        usuario.setNombreUsuario(dto.getNombres() + " " + dto.getApellidos());
        Usuario usuarioGuardado = usuarioRepository.save(usuario);

        Medico medico = new Medico();
        medico.setUsuario(usuarioGuardado);
        medico.setDni(dto.getDni());
        medico.setCorreo(dto.getCorreo());
        medico.setTelefono(dto.getTelefono());
        medico.setNombres(dto.getNombres());
        medico.setApellidos(dto.getApellidos());
        medico.setCodigoMedico(dto.getCodigoMedico());
        medico.setEspecialidad(dto.getEspecialidad());

        return medicoRepository.save(medico);
    }

}
