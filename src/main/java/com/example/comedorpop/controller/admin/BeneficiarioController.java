package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Beneficiario;
import com.example.comedorpop.model.EstadoBeneficiario;
import com.example.comedorpop.service.BeneficiarioService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/beneficiarios")
public class BeneficiarioController {

    @Autowired
    private BeneficiarioService beneficiarioService;

    @GetMapping
    public String listar(@RequestParam(value = "buscar", required = false) String buscar,
                         Model model) {

        List<Beneficiario> lista;

        if (buscar != null && !buscar.trim().isEmpty()) {
            lista = beneficiarioService.buscarPorDniONombre(buscar);
        } else {
            lista = beneficiarioService.listarTodos();
        }

        model.addAttribute("lista", lista);
        model.addAttribute("buscar", buscar);

        return "admin/beneficiarios-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("beneficiario", new Beneficiario());
        return "admin/beneficiario-nuevo";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Beneficiario b) {
        if (b.getEstado() == null) {
            b.setEstado(EstadoBeneficiario.ACTIVO);
        }
        beneficiarioService.guardar(b);
        return "redirect:/admin/beneficiarios";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("beneficiario", beneficiarioService.buscarPorId(id));
        return "admin/beneficiario-editar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Beneficiario b) {
        beneficiarioService.guardar(b);
        return "redirect:/admin/beneficiarios";
    }

    @PostMapping("/cambiar-estado/{id}")
    public String cambiarEstado(@PathVariable Long id) {

        Beneficiario b = beneficiarioService.buscarPorId(id);

        if (b == null) {
            return "redirect:/admin/beneficiarios";
        }

        switch (b.getEstado()) {
            case ACTIVO:
                b.setEstado(EstadoBeneficiario.SUSPENDIDO);
                break;

            case SUSPENDIDO:
                b.setEstado(EstadoBeneficiario.ACTIVO);
                break;

            case BAJA:
                break;
        }

        beneficiarioService.guardar(b);

        return "redirect:/admin/beneficiarios";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        beneficiarioService.eliminar(id);
        return "redirect:/admin/beneficiarios";
    }
}
