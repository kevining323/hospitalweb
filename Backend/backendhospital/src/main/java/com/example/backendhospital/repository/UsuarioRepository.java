package com.example.backendhospital.repository;

import com.example.backendhospital.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByDniAndContrasena(String dni, String contrasena);
    Optional<Usuario> findByDni(String dni);
    List<Usuario> findByRol(String rol);
}
