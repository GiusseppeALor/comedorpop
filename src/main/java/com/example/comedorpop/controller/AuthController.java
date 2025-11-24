package com.example.comedorpop.controller;

import com.example.comedorpop.model.Usuario;
import com.example.comedorpop.model.RolUsuario;
import com.example.comedorpop.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

@Controller
public class AuthController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/login")
    public String mostrarLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String procesarLogin(@RequestParam String email,
                                @RequestParam String password,
                                HttpSession session,
                                Model model) {

        Usuario usuario = usuarioRepository.findByEmail(email);

        if (usuario == null || !usuario.getPassword().equals(password)) {
            model.addAttribute("error", "Correo o contraseña incorrectos.");
            return "login";
        }

        session.setAttribute("usuarioLogueado", usuario);

        if (usuario.getRol() == RolUsuario.ADMIN) {
            return "redirect:/admin/dashboard";
        }
        else if (usuario.getRol() == RolUsuario.VOLUNTARIO) {
            return "redirect:/voluntario/inicio";
        }
        else {
            return "redirect:/beneficiario/dashboard";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/registro/admin")
    public String mostrarRegistroAdmin(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro-admin";
    }

    @PostMapping("/registro/admin")
    public String registrarAdmin(@ModelAttribute Usuario usuario) {

        usuario.setRol(RolUsuario.ADMIN);
        usuario.setActivo(true);

        usuarioRepository.save(usuario);

        return "redirect:/login";
    }

    @GetMapping("/registro/voluntario")
    public String mostrarRegistroVoluntario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro-voluntario";
    }

    @PostMapping("/registro/voluntario")
    public String registrarVoluntario(@ModelAttribute Usuario usuario) {

        usuario.setRol(RolUsuario.VOLUNTARIO);
        usuario.setActivo(true);

        usuarioRepository.save(usuario);

        return "redirect:/login";
    }
}
