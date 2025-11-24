package com.example.comedorpop.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.comedorpop.service.BeneficiarioService;
import com.example.comedorpop.service.EntregaService;
import com.example.comedorpop.service.RacionService;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired
    private RacionService racionService;

    @Autowired
    private EntregaService entregaService;

    @Autowired
    private BeneficiarioService beneficiarioService;

    @GetMapping("/dashboard")
    public String dashboardHome() {
        return "admin/admin-dashboard"; 
    }

    @GetMapping("/dashboard-general")
    public String dashboardGeneral(Model model) {

        model.addAttribute("racionesHoy", racionService.stockTotal());
        model.addAttribute("entregasHoy", entregaService.entregasHoy());
        model.addAttribute("beneficiariosHoy", entregaService.beneficiariosAtendidosHoy());

        return "admin/dashboard-general";
    }
}
