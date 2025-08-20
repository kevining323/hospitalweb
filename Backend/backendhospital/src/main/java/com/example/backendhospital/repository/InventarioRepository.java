package com.example.backendhospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backendhospital.entity.Inventario;
import com.example.backendhospital.entity.Medicamento;

import java.util.Optional;

public interface InventarioRepository extends JpaRepository<Inventario, Long> {
    Optional<Inventario> findByMedicamento(Medicamento medicamento);
}
