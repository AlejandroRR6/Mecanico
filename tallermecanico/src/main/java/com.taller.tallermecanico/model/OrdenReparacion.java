package com.taller.tallermecanico.model;

import com.taller.tallermecanico.enums.EstadoOrden;

import java.time.LocalDate;

public class OrdenReparacion {

    private Long id;

    private Long mecanicoId;

    private String numeroOrden;

    private String descripcion;

    private EstadoOrden estadoOrden;

    private LocalDate fechaAsignacion;

    public OrdenReparacion() {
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

    public String getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(
            String numeroOrden) {

        this.numeroOrden = numeroOrden;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(
            String descripcion) {

        this.descripcion = descripcion;
    }

    public EstadoOrden getEstadoOrden() {
        return estadoOrden;
    }

    public void setEstadoOrden(
            EstadoOrden estadoOrden) {

        this.estadoOrden = estadoOrden;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public void setFechaAsignacion(
            LocalDate fechaAsignacion) {

        this.fechaAsignacion =
                fechaAsignacion;
    }
}