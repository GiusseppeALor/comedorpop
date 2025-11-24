package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Entrega;
import com.example.comedorpop.model.Notification;
import com.example.comedorpop.service.BeneficiarioService;
import com.example.comedorpop.service.RacionService;
import com.example.comedorpop.service.EntregaService;
import com.example.comedorpop.service.NotificationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/entregas")
public class EntregaController {

    @Autowired
    private EntregaService entregaService;

    @Autowired
    private BeneficiarioService beneficiarioService;

    @Autowired
    private RacionService racionService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", entregaService.listarTodas());
        return "admin/entregas-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("entrega", new Entrega());
        model.addAttribute("beneficiarios", beneficiarioService.listarTodos());
        model.addAttribute("raciones", racionService.listarTodas());
        return "admin/entrega-nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Entrega e) {

        entregaService.guardar(e);
        Notification noti = new Notification();
        noti.setTitulo("Nueva entrega registrada");
        noti.setMensaje(
            "Se ha registrado una entrega para usted. " +
            "Ración: " + e.getRacion().getNombre() +
            " | Fecha: " + e.getFecha()
        );

        noti.setDestinatario("Beneficiarios");

        notificationService.guardar(noti);

        return "redirect:/admin/entregas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("entrega", entregaService.buscarPorId(id));
        model.addAttribute("beneficiarios", beneficiarioService.listarTodos());
        model.addAttribute("raciones", racionService.listarTodas());
        return "admin/entrega-editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Entrega entrega) {
        entregaService.guardar(entrega);
        return "redirect:/admin/entregas";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        entregaService.eliminar(id);
        return "redirect:/admin/entregas";
    }
}
