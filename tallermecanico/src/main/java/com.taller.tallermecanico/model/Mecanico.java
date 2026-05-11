package com.taller.tallermecanico.model;

import java.time.LocalDate;

import com.taller.tallermecanico.enums.TipoEspecialidad;

public class Mecanico {

    private Long id;

    private String nombreCompleto;

    private LocalDate fechaContratacion;

    private TipoEspecialidad tipoEspecialidad;

    private Boolean activo;

    public Mecanico() {
    }

    public Mecanico(Long id, String nombreCompleto,
                    LocalDate fechaContratacion,
                    TipoEspecialidad tipoEspecialidad,
                    Boolean activo) {

        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.fechaContratacion = fechaContratacion;
        this.tipoEspecialidad = tipoEspecialidad;
        this.activo = activo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public LocalDate getFechaContratacion() {
        return fechaContratacion;
    }

    public void setFechaContratacion(LocalDate fechaContratacion) {
        this.fechaContratacion = fechaContratacion;
    }

    public TipoEspecialidad getTipoEspecialidad() {
        return tipoEspecialidad;
    }

    public void setTipoEspecialidad(TipoEspecialidad tipoEspecialidad) {
        this.tipoEspecialidad = tipoEspecialidad;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
}