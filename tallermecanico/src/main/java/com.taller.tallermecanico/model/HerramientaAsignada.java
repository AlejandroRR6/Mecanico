package com.taller.tallermecanico.model;

import com.taller.tallermecanico.enums.EstadoUso;

import java.time.LocalDate;

public class HerramientaAsignada {

    private Long id;

    private Long mecanicoId;

    private Long herramientaId;

    private LocalDate fechaAsignacion;

    private EstadoUso estadoUso;

    private String prioridadUso;

    public HerramientaAsignada() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMecanicoId() {
        return mecanicoId;
    }

    public void setMecanicoId(Long mecanicoId) {
        this.mecanicoId = mecanicoId;
    }

    public Long getHerramientaId() {
        return herramientaId;
    }

    public void setHerramientaId(Long herramientaId) {
        this.herramientaId = herramientaId;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(
            LocalDate fechaAsignacion) {

        this.fechaAsignacion =
                fechaAsignacion;
    }

    public EstadoUso getEstadoUso() {
        return estadoUso;
    }

    public void setEstadoUso(
            EstadoUso estadoUso) {

        this.estadoUso = estadoUso;
    }

    public String getPrioridadUso() {
        return prioridadUso;
    }

    public void setPrioridadUso(
            String prioridadUso) {

        this.prioridadUso = prioridadUso;
    }
}