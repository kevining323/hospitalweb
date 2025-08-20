package com.example.backendhospital.dto;

public class RecetaDTO {
    private Long idPaciente;
    private Long idMedico;
    private String medicamento;
    private String indicaciones;

    public RecetaDTO(Long idPaciente, Long idMedico, String medicamento, String indicaciones) {
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.medicamento = medicamento;
        this.indicaciones = indicaciones;
    }

    public Long getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(Long idPaciente) {
        this.idPaciente = idPaciente;
    }

    public Long getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(Long idMedico) {
        this.idMedico = idMedico;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }
    

    
}
