package com.example.comedorpop.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "planes_raciones")
public class PlanRacionDia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "racion_id")
    private Racion racion;

    private Integer cantidad;

    public PlanRacionDia() {
    }

    public PlanRacionDia(LocalDate fecha, Racion racion, Integer cantidad) {
        this.fecha = fecha;
        this.racion = racion;
        this.cantidad = cantidad;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Racion getRacion() {
        return racion;
    }

    public void setRacion(Racion racion) {
        this.racion = racion;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "PlanRacionDia{id=" + id +
                ", fecha=" + fecha +
                ", racion=" + racion +
                ", cantidad=" + cantidad + '}';
    }
}
