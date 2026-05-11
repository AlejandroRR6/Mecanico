package com.taller.tallermecanico.model;

public class Herramienta {

    private Long id;

    private String nombreHerramienta;

    private String marca;

    private String tipoHerramienta;

    private Boolean disponible;

    public Herramienta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreHerramienta() {
        return nombreHerramienta;
    }

    public void setNombreHerramienta(
            String nombreHerramienta) {

        this.nombreHerramienta =
                nombreHerramienta;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipoHerramienta() {
        return tipoHerramienta;
    }

    public void setTipoHerramienta(
            String tipoHerramienta) {

        this.tipoHerramienta =
                tipoHerramienta;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(
            Boolean disponible) {

        this.disponible = disponible;
    }
}