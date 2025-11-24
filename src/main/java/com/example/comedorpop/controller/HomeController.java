package com.example.comedorpop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/informacion-sistema")
    public String info() {
        return "informacion-sistema"; 
    }
}
