package com.example.backendhospital.controller;

import com.example.backendhospital.dto.RegistroMedicoDTO;
import com.example.backendhospital.dto.RegistroPacienteDTO;
import com.example.backendhospital.entity.Medico;
import com.example.backendhospital.entity.Paciente;
import com.example.backendhospital.entity.Usuario;
import com.example.backendhospital.service.UsuarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/registro")
    public Usuario registrarUsuario(@RequestBody Usuario usuario) {
        return usuarioService.registrarUsuario(usuario);
    }

    @PostMapping("/login")
    public Optional<Usuario> login(@RequestBody Usuario usuario) {
        return usuarioService.login(usuario.getDni(), usuario.getContrasena());
    }

    @GetMapping("/buscar/{dni}")
    public Optional<Usuario> obtenerUsuarioPorDni(@PathVariable String dni) {
        return usuarioService.obtenerUsuarioPorDni(dni);
    }

    @GetMapping("/rol/{rol}")
    public List<Usuario> listarUsuariosPorRol(@PathVariable String rol) {
        return usuarioService.listarUsuariosPorRol(rol);
    }

    @PostMapping("/registrar-paciente")
    public ResponseEntity<?> registrarPaciente(@RequestBody RegistroPacienteDTO dto) {
        try {
            Paciente paciente = usuarioService.registrarPaciente(dto);
            return ResponseEntity.ok(paciente);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/registrar-medico")
    public ResponseEntity<?> registrarMedico(@RequestBody RegistroMedicoDTO dto) {
        try {
            Medico medico = usuarioService.registrarMedico(dto);
            return ResponseEntity.ok(medico);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}
