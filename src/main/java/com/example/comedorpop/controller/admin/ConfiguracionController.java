package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.ComedorConfig;
import com.example.comedorpop.service.ComedorConfigService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/configuracion")
public class ConfiguracionController {

    @Autowired
    private ComedorConfigService service;

    @GetMapping
    public String verConfiguracion(Model model) {
        ComedorConfig config = service.obtenerConfig();
        if (config == null) {
            config = new ComedorConfig();
        }
        model.addAttribute("config", config);
        return "admin/configuracion";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute ComedorConfig config) {
        service.guardar(config);
        return "redirect:/admin/configuracion?success";
    }    
}
