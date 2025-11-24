package com.example.comedorpop.service;

import com.example.comedorpop.model.ComedorConfig;
import com.example.comedorpop.repository.ComedorConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ComedorConfigService {

    @Autowired
    private ComedorConfigRepository repository;

    public ComedorConfig obtenerConfig() {
        return repository.findAll().stream().findFirst().orElse(null);
    }

    public void guardar(ComedorConfig config) {
        repository.save(config);
    }
}
