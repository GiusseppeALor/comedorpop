package com.example.comedorpop.repository;

import com.example.comedorpop.model.Beneficiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    @Query("SELECT b FROM Beneficiario b " +
           "WHERE b.dni LIKE %:texto% " +
           "OR b.nombres LIKE %:texto% " +
           "OR b.apellidos LIKE %:texto%")
    List<Beneficiario> buscarPorDniONombre(String texto);
}
