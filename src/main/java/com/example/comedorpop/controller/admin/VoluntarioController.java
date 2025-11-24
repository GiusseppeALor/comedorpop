package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Usuario;
import com.example.comedorpop.model.Voluntario;
import com.example.comedorpop.service.VoluntarioService;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/voluntarios")
public class VoluntarioController {

    @Autowired
    private VoluntarioService voluntarioService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("lista", voluntarioService.listarTodos());
        return "admin/voluntarios-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("voluntario", new Voluntario());
        return "admin/voluntario-nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Voluntario voluntario) {
        voluntarioService.guardar(voluntario);
        return "redirect:/admin/voluntarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("voluntario", voluntarioService.obtenerPorId(id));
        return "admin/voluntario-editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Voluntario voluntario) {
        voluntarioService.guardar(voluntario);
        return "redirect:/admin/voluntarios";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        voluntarioService.eliminar(id);
        return "redirect:/admin/voluntarios";
    }

}
