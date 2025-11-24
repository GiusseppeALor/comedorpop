package com.example.comedorpop.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "entregas")
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Beneficiario beneficiario;

    @ManyToOne
    private Racion racion;

    private LocalDate fecha;
    private LocalTime hora;

    @Enumerated(EnumType.STRING)
    private EstadoEntrega estado;

    public Entrega() {
    }

    public Entrega(Beneficiario beneficiario, Racion racion) {
        this.beneficiario = beneficiario;
        this.racion = racion;
        this.fecha = LocalDate.now();
        this.hora = LocalTime.now();
        this.estado = EstadoEntrega.ENTREGADO;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public void setBeneficiario(Beneficiario beneficiario) {
        this.beneficiario = beneficiario;
    }

    public Racion getRacion() {
        return racion;
    }

    public void setRacion(Racion racion) {
        this.racion = racion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public EstadoEntrega getEstado() {
        return estado;
    }

    public void setEstado(EstadoEntrega estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Entrega{id=" + id +
                ", beneficiario=" + beneficiario +
                ", racion=" + racion +
                ", fecha=" + fecha +
                ", hora=" + hora +
                ", estado=" + estado + '}';
    }
}
