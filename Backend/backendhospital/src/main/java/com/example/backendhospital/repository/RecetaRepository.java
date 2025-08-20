package com.example.backendhospital.repository;

import com.example.backendhospital.entity.Receta;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaRepository extends JpaRepository<Receta, Long> {
    List<Receta> findByPacienteId(Long idPaciente);
}
