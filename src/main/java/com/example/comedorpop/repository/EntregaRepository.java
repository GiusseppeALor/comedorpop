package com.example.comedorpop.repository;

import com.example.comedorpop.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {

    Long countByFecha(LocalDate fecha);

    @Query("SELECT COUNT(DISTINCT e.beneficiario.id) FROM Entrega e WHERE e.fecha = :fecha")
    Long countDistinctBeneficiarioByFecha(LocalDate fecha);
}
