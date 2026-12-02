package com.tecsup.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Postulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long idVacante;
    private String nombrePostulante;
    private String correo;
    private LocalDate fecha;
    private String estado;

    public Postulacion() {
    }

    public Postulacion(Long id, Long idVacante, String nombrePostulante,
                       String correo, LocalDate fecha, String estado) {
        this.id = id;
        this.idVacante = idVacante;
        this.nombrePostulante = nombrePostulante;
        this.correo = correo;
        this.fecha = fecha;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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
