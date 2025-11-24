package com.example.comedorpop.model;

import jakarta.persistence.*;

@Entity
@Table(name = "comedor_config")
public class ComedorConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String direccion;
    private String responsable;
    private String telefono;
    private Integer capacidadDiaria;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getResponsable() {
        return responsable;
    }
    public void setResponsable(String responsable) {
        this.responsable = responsable;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Integer getCapacidadDiaria() {
        return capacidadDiaria;
    }
    public void setCapacidadDiaria(Integer capacidadDiaria) {
        this.capacidadDiaria = capacidadDiaria;
    }
}
