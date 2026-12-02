package com.tecsup.dto;

import java.time.LocalDate;

// Respuesta completa: datos de la postulacion + datos de su vacante
public class PostulacionRespuestaDTO {

    private Long id;
    private String nombrePostulante;
    private String correo;
    private LocalDate fecha;
    private String estado;
    private VacanteDTO vacante;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public VacanteDTO getVacante() {
        return vacante;
    }

    public void setVacante(VacanteDTO vacante) {
        this.vacante = vacante;
    }
}
