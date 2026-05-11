package com.taller.tallermecanico.model;

import java.time.LocalDate;
import com.taller.tallermecanico.enums.EstadoCertificado;

public class CertificadoMecanico {

    private Long id;

    private Long mecanicoId;

    private String numeroCertificado;

    private LocalDate fechaVencimiento;

    private EstadoCertificado estadoCertificado;

    private String nivelCertificacion;

    public CertificadoMecanico() {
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

    public String getNumeroCertificado() {
        return numeroCertificado;
    }

    public void setNumeroCertificado(String numeroCertificado) {
        this.numeroCertificado = numeroCertificado;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public EstadoCertificado getEstadoCertificado() {
        return estadoCertificado;
    }

    public void setEstadoCertificado(
            EstadoCertificado estadoCertificado) {

        this.estadoCertificado = estadoCertificado;
    }

    public String getNivelCertificacion() {
        return nivelCertificacion;
    }

    public void setNivelCertificacion(
            String nivelCertificacion) {

        this.nivelCertificacion =
                nivelCertificacion;
    }
}