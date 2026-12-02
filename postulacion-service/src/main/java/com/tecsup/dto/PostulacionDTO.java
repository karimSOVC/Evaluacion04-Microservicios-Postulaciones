package com.tecsup.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class PostulacionDTO {

    @NotNull(message = "El idVacante es obligatorio")
    private Long idVacante;

    @NotBlank(message = "El nombre del postulante es obligatorio")
    private String nombrePostulante;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "El correo no tiene un formato válido")
    private String correo;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "El estado es obligatorio")
    private String estado;

    public Long getIdVacante() {
        return idVacante;
    }

    public void setIdVacante(Long idVacante) {
        this.idVacante = idVacante;
    }

    public String getNombrePostulante() {
        return nombrePostulante;
    }

    public void setNombrePostulante(String nombrePostulante) {
        this.nombrePostulante = nombrePostulante;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
