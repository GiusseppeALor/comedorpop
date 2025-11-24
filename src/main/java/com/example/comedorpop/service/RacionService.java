package com.example.comedorpop.service;

import com.example.comedorpop.model.Racion;
import java.util.List;

public interface RacionService {

    List<Racion> listarTodas();
    Racion buscarPorId(Long id);
    Racion guardar(Racion r);
    void eliminar(Long id);

    Integer racionesDisponiblesHoy();
    Integer stockTotal();

}
