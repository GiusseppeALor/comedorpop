package com.example.comedorpop.service.impl;

import com.example.comedorpop.model.Voluntario;
import com.example.comedorpop.repository.VoluntarioRepository;
import com.example.comedorpop.service.VoluntarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoluntarioServiceImpl implements VoluntarioService {

    @Autowired
    private VoluntarioRepository voluntarioRepository;

    @Override
    public List<Voluntario> listarTodos() {
        return voluntarioRepository.findAll();
    }

    @Override
    public Voluntario obtenerPorId(Long id) {
        return voluntarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Voluntario no encontrado con ID: " + id));
    }

    @Override
    public Voluntario guardar(Voluntario voluntario) {
        return voluntarioRepository.save(voluntario);
    }

    @Override
    public void eliminar(Long id) {
        voluntarioRepository.deleteById(id);
    }
}
