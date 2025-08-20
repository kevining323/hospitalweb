package com.example.backendhospital.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backendhospital.entity.Dispensado;
import com.example.backendhospital.entity.Inventario;
import com.example.backendhospital.entity.Medicamento;

public interface DispensadoRepository extends JpaRepository<Dispensado, Long> {
    Optional<Inventario> findByMedicamento(Medicamento medicamento);
}