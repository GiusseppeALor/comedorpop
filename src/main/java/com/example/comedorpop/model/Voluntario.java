package com.example.comedorpop.model;

import jakarta.persistence.*;

@Entity
public class Voluntario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String dni;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String direccion;
    private String habilidades;

    @Enumerated(EnumType.STRING)
    private EstadoVoluntario estado = EstadoVoluntario.ACTIVO;

    public Long getId() { 
        return id; 
    }
    public void setId(Long id) { 
        this.id = id; 
    }

    public String getDni() { 
        return dni; 
    }
    public void setDni(String dni) { 
        this.dni = dni; 
    }

    public String getNombres() { 
        return nombres; 
    }
    public void setNombres(String nombres) { 
        this.nombres = nombres; 
    }

    public String getApellidos() { 
        return apellidos; 
    }
    public void setApellidos(String apellidos) { 
        this.apellidos = apellidos; 
    }

    public String getTelefono() { 
        return telefono; 
    }
    public void setTelefono(String telefono) { 
        this.telefono = telefono; 
    }

    public String getDireccion() { 
        return direccion; 
    }
    public void setDireccion(String direccion) { 
        this.direccion = direccion; 
    }

    public String getHabilidades() { 
        return habilidades; 
    }
    public void setHabilidades(String habilidades) { 
        this.habilidades = habilidades; 
    }

    public EstadoVoluntario getEstado() { 
        return estado; 
    }
    public void setEstado(EstadoVoluntario estado) { 
        this.estado = estado; 
    }
}
