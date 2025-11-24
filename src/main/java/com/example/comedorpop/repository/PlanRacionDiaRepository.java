package com.example.comedorpop.repository;

import com.example.comedorpop.model.PlanRacionDia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface PlanRacionDiaRepository extends JpaRepository<PlanRacionDia, Long> {

    @Query("SELECT COALESCE(SUM(p.cantidad), 0) FROM PlanRacionDia p WHERE p.fecha = :fecha")
    Integer totalRacionesPlanificadasPorFecha(LocalDate fecha);
}
