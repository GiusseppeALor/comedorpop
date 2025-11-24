package com.example.comedorpop.service.impl;

import com.example.comedorpop.model.Beneficiario;
import com.example.comedorpop.repository.BeneficiarioRepository;
import com.example.comedorpop.service.BeneficiarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    @Autowired
    private BeneficiarioRepository beneficiarioRepository;

    @Override
    public List<Beneficiario> listarTodos() {
        return beneficiarioRepository.findAll();
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        return beneficiarioRepository.findById(id).orElse(null);
    }

    @Override
    public Beneficiario guardar(Beneficiario b) {
        return beneficiarioRepository.save(b);
    }

    @Override
    public void eliminar(Long id) {
        beneficiarioRepository.deleteById(id);
    }

    @Override
    public List<Beneficiario> buscarPorDniONombre(String texto) {
        return beneficiarioRepository.buscarPorDniONombre(texto);
    }
}
