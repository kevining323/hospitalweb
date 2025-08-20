package com.example.backendhospital.dto;

public class InventarioDTO {
    private Long idMedicamento;
    private int cantidad;
    private int cantidadMinima;

    public InventarioDTO(Long idMedicamento, int cantidad, int cantidadMinima) {
        this.idMedicamento = idMedicamento;
        this.cantidad = cantidad;
        this.cantidadMinima = cantidadMinima;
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
    public int getCantidadMinima() {
        return cantidadMinima;
    }
    public void setCantidadMinima(int cantidadMinima) {
        this.cantidadMinima = cantidadMinima;
    }

    
}
