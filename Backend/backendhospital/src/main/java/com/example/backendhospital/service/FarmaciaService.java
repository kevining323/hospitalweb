package com.example.backendhospital.service;

import com.example.backendhospital.dto.DispensadoDTO;
import com.example.backendhospital.dto.InventarioDTO;
import com.example.backendhospital.entity.Dispensado;
import com.example.backendhospital.entity.Dispensado.MetodoPago;
import com.example.backendhospital.entity.Inventario;
import com.example.backendhospital.entity.Medicamento;
import com.example.backendhospital.entity.Receta;
import com.example.backendhospital.repository.DispensadoRepository;
import com.example.backendhospital.repository.InventarioRepository;
import com.example.backendhospital.repository.MedicamentoRepository;
import com.example.backendhospital.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class FarmaciaService {

    @Autowired
    private InventarioRepository inventarioRepository;

    @Autowired
    private DispensadoRepository dispensadoRepository;
    @Autowired
    private MedicamentoRepository medicamentoRepository;

    @Autowired
    private RecetaRepository recetaRepository;

    public String despacharMedicamento(DispensadoDTO dto) {
        Medicamento medicamento = new Medicamento();
        medicamento.setId(dto.getIdMedicamento().intValue());

        Optional<Receta> recetaOpt = recetaRepository.findById(dto.getIdReceta());
        if (recetaOpt.isEmpty()) {
            return "Receta no encontrada ";
        }

        Optional<Inventario> inventarioOpt = inventarioRepository.findByMedicamento(medicamento);
        if (inventarioOpt.isEmpty()) {
            return "Medicamento no registrado en el inventario ";
        }

        Inventario inventario = inventarioOpt.get();

        if (inventario.getCantidad() < dto.getCantidad()) {
            return "No hay stock suficiente ";
        }

        inventario.setCantidad(inventario.getCantidad() - dto.getCantidad());
        inventarioRepository.save(inventario);




        // Registramos el despacho
        Dispensado dispensado = new Dispensado();
        dispensado.setReceta(recetaOpt.get());
        dispensado.setMedicamento(medicamento); 
        dispensado.setCantidad(dto.getCantidad());
        dispensado.setMetodoPago(MetodoPago.valueOf(dto.getMetodoPago()));
        dispensado.setFecha(dto.getFecha() != null ? dto.getFecha() : LocalDate.now());

        dispensadoRepository.save(dispensado);

        return "Medicamento despachado correctamente ";
    }


        public String agregarOActualizarStock(InventarioDTO dto) {
            Medicamento medicamento = new Medicamento();
            medicamento.setId(dto.getIdMedicamento().intValue()); 

            Optional<Inventario> inventarioOpt = inventarioRepository.findByMedicamento(medicamento);

            if (inventarioOpt.isPresent()) {
                Inventario inventario = inventarioOpt.get();
                inventario.setCantidad(inventario.getCantidad() + dto.getCantidad());
                inventario.setCantidadMinima(dto.getCantidadMinima());
                inventarioRepository.save(inventario);
                return "Stock actualizado correctamente para medicamento ID " + medicamento.getId();
            } else {
                Inventario nuevo = new Inventario();
                nuevo.setMedicamento(medicamento); 
                nuevo.setCantidad(dto.getCantidad());
                nuevo.setCantidadMinima(dto.getCantidadMinima());
                inventarioRepository.save(nuevo);
                return "Nuevo medicamento agregado al inventario 🆕: " + medicamento.getId();
            }
        }


}


