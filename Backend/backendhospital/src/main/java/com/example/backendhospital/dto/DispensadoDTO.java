package com.example.backendhospital.dto;

import java.time.LocalDate;

public class DispensadoDTO {
    private Long idReceta;
    private Long idMedicamento;
    private int cantidad;
    private String metodoPago; // "SIS" o "EsSalud"
    private LocalDate fecha;

    public DispensadoDTO(Long idReceta, Long idMedicamento, int cantidad, String metodoPago, LocalDate fecha) {
        this.idReceta = idReceta;
        this.idMedicamento = idMedicamento;
        this.cantidad = cantidad;
        this.metodoPago = metodoPago;
        this.fecha = fecha;
    }

    public Long getIdReceta() {
        return idReceta;
    }

    public void setIdReceta(Long idReceta) {
        this.idReceta = idReceta;
    }

    public Long getIdMedicamento() {
        return idMedicamento;
    }

    public void setIdMedicamento(Long idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    
    
}

