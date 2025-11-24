package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Racion;
import com.example.comedorpop.service.RacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/raciones")
public class RacionController {

    @Autowired
    private RacionService racionService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", racionService.listarTodas());
        return "admin/raciones-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("racion", new Racion());
        return "admin/racion-nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Racion r) {
        racionService.guardar(r);
        return "redirect:/admin/raciones";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("racion", racionService.buscarPorId(id));
        return "admin/racion-editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Racion r) {
        racionService.guardar(r);
        return "redirect:/admin/raciones";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        racionService.eliminar(id);
        return "redirect:/admin/raciones";
    }
}
