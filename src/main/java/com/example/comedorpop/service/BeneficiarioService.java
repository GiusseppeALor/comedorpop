package com.example.comedorpop.service;

import com.example.comedorpop.model.Beneficiario;

import java.util.List;

public interface BeneficiarioService {

    List<Beneficiario> listarTodos();
    Beneficiario buscarPorId(Long id);
    Beneficiario guardar(Beneficiario b);
    void eliminar(Long id);

    List<Beneficiario> buscarPorDniONombre(String texto);
}
