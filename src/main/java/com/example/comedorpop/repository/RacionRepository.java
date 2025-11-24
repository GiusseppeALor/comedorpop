package com.example.comedorpop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.example.comedorpop.model.Racion;

public interface RacionRepository extends JpaRepository<Racion, Long> {

    @Query("SELECT SUM(r.stock) FROM Racion r")
    Integer totalStock();
}
