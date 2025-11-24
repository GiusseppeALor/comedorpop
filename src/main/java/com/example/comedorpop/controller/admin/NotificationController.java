package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Notification;
import com.example.comedorpop.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/notificaciones")
public class NotificationController {

    @Autowired
    private NotificationService service;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("lista", service.listarTodas());
        return "admin/notificaciones-lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("notificacion", new Notification());
        return "admin/notificacion-nueva";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Notification n) {
        service.guardar(n);
        return "redirect:/admin/notificaciones";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/admin/notificaciones";
    }
}
