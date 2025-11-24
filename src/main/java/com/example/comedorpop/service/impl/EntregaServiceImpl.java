package com.example.comedorpop.service.impl;

import com.example.comedorpop.model.Entrega;
import com.example.comedorpop.repository.EntregaRepository;
import com.example.comedorpop.service.EntregaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EntregaServiceImpl implements EntregaService {

    @Autowired
    private EntregaRepository entregaRepository;

    @Override
    public List<Entrega> listarTodas() {
        return entregaRepository.findAll();
    }

    @Override
    public Entrega buscarPorId(Long id) {
        return entregaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entrega no encontrada"));
    }

    @Override
    public Entrega guardar(Entrega entrega) {
        return entregaRepository.save(entrega);
    }

    @Override
    public void eliminar(Long id) {
        entregaRepository.deleteById(id);
    }

    @Override
    public Long entregasHoy() {
        Long total = entregaRepository.countByFecha(LocalDate.now());
        return (total != null) ? total : 0L;
    }

    @Override
    public Long beneficiariosAtendidosHoy() {
        Long total = entregaRepository.countDistinctBeneficiarioByFecha(LocalDate.now());
        return (total != null) ? total : 0L;
    }

}

