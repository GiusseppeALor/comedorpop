package com.example.comedorpop.service.impl;

import com.example.comedorpop.repository.PlanRacionDiaRepository;
import com.example.comedorpop.repository.EntregaRepository;
import com.example.comedorpop.repository.RacionRepository;
import com.example.comedorpop.service.RacionService;
import com.example.comedorpop.model.Racion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RacionServiceImpl implements RacionService {

    @Autowired
    private RacionRepository racionRepository;

    @Autowired
    private PlanRacionDiaRepository planRepository;

    @Autowired
    private EntregaRepository entregaRepository;

    @Override
    public List<Racion> listarTodas() {
        return racionRepository.findAll();
    }

    @Override
    public Racion buscarPorId(Long id) {
        return racionRepository.findById(id).orElse(null);
    }

    @Override
    public Racion guardar(Racion r) {
        return racionRepository.save(r);
    }

    @Override
    public void eliminar(Long id) {
        racionRepository.deleteById(id);
    }

    @Override
    public Integer racionesDisponiblesHoy() {

        LocalDate hoy = LocalDate.now();

        Integer planificadas = planRepository.totalRacionesPlanificadasPorFecha(hoy);
        if (planificadas == null) planificadas = 0;

        Long entregadas = entregaRepository.countByFecha(hoy);
        if (entregadas == null) entregadas = 0L;

        int disponibles = planificadas - entregadas.intValue();
        return Math.max(disponibles, 0);
    }

    @Override
    public Integer stockTotal() {
        Integer total = racionRepository.totalStock();
        return (total != null) ? total : 0;
    }

}
