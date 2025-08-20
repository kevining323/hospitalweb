package com.example.backendhospital.dto;



    import java.time.LocalDate;
    import java.time.LocalTime;


public class DisponibilidadDTO {
    private LocalDate fecha;
    private LocalTime hora;
    private Long idMedico;
    private String estado; // "DISPONIBLE", "OCUPADO", "CANCELADO"
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public LocalTime getHora() {
        return hora;
    }
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    public Long getIdMedico() {
        return idMedico;
    }
    public void setIdMedico(Long idMedico) {
        this.idMedico = idMedico;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }

    
    
}
