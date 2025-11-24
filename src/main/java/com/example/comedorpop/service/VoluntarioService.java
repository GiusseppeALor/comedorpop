package com.example.comedorpop.service;

import com.example.comedorpop.model.Voluntario;
import java.util.List;

public interface VoluntarioService {
    List<Voluntario> listarTodos();
    Voluntario obtenerPorId(Long id);
    Voluntario guardar(Voluntario voluntario);
    void eliminar(Long id);
}
