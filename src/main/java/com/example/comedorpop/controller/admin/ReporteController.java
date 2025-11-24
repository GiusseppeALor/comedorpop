package com.example.comedorpop.controller.admin;

import com.example.comedorpop.model.Entrega;
import com.example.comedorpop.service.BeneficiarioService;
import com.example.comedorpop.service.EntregaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/admin/reportes")
public class ReporteController {

    @Autowired
    private BeneficiarioService beneficiarioService;

    @Autowired
    private EntregaService entregaService;

    @GetMapping
    public String index() {
        return "admin/reportes-menu";
    }

    @GetMapping("/beneficiarios-activos")
    public String reporteActivos(Model model) {
        model.addAttribute("lista",
                beneficiarioService.listarTodos()
                        .stream()
                        .filter(b -> b.getEstado().name().equals("ACTIVO"))
                        .toList()
        );
        return "admin/reporte-beneficiarios-activos";
    }

    @GetMapping("/consumo-raciones")
    public String reporteRaciones(Model model) {

        List<Entrega> entregas = entregaService.listarTodas();

        Map<String, Long> consumoRaciones = entregas.stream()
                .collect(Collectors.groupingBy(e -> e.getRacion().getNombre(), Collectors.counting()));

        model.addAttribute("raciones", consumoRaciones);

        return "admin/reporte-consumo-raciones";
    }

    @GetMapping("/mensual")
    public String reporteMensual(Model model) {

        List<Entrega> entregas = entregaService.listarTodas();

        Map<Integer, Long> consumoMensual = entregas.stream()
                .collect(Collectors.groupingBy(e -> e.getFecha().getMonthValue(), Collectors.counting()));

        model.addAttribute("mensual", consumoMensual);

        return "admin/reporte-mensual";
    }
}
