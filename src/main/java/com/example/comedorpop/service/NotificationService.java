package com.example.comedorpop.service;

import com.example.comedorpop.model.Notification;
import com.example.comedorpop.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository repo;

    public Notification guardar(Notification n) {
        return repo.save(n);
    }

    public List<Notification> listarTodas() {
        return repo.findAll();
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}
