package com.taller.tallermecanico.model;

public class PerfilMecanico {

    private Long id;

    private String direccion;

    private String telefono;

    private String correo;

    private Long mecanicoId;

    public PerfilMecanico() {
    }

    public PerfilMecanico(Long id,
                          String direccion,
                          String telefono,
                          String correo,
                          Long mecanicoId) {

        this.id = id;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.mecanicoId = mecanicoId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public Long getMecanicoId() {
        return mecanicoId;
    }

    public void setMecanicoId(Long mecanicoId) {
        this.mecanicoId = mecanicoId;
    }
}