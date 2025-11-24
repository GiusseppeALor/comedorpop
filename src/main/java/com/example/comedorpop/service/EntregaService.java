package com.example.comedorpop.service;

import com.example.comedorpop.model.Entrega;
import java.util.List;

public interface EntregaService {

    List<Entrega> listarTodas();
    Entrega buscarPorId(Long id);
    Entrega guardar(Entrega entrega);
    void eliminar(Long id);

    Long entregasHoy();
Long beneficiariosAtendidosHoy();

}
