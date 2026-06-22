package com.boletos.controller;

import com.boletos.entity.Usuario;
import com.boletos.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository usuarioRepo;

    
    @GetMapping("/")
    public String raiz() {
        return "redirect:/login";
    }

    
    @GetMapping("/login")
    public String login() {
        return "login"; // templates/login.html
    }

    
    @PostMapping("/login")
    public String autenticarUsuario(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        Usuario usuario = usuarioRepo.findByUsernameAndEstado(username, "ACTIVO");

        if (usuario != null && usuario.getPassword().equals(password)) {
            String rol = usuario.getRol().getNombre();
            System.out.println("Rol encontrado: " + rol);

            if ("ADMINISTRADOR".equalsIgnoreCase(rol)) {
                session.setAttribute("adminLogueado", usuario.getUsername());
                return "redirect:/admin/menu";
            } else if ("AGENTE_VENTAS".equalsIgnoreCase(rol)) {
                session.setAttribute("usuarioLogueado", usuario.getUsername());
                return "redirect:/menu";
            } else {
                model.addAttribute("error", "Rol no reconocido: " + rol);
                return "login";
            }
        } else {
            model.addAttribute("error", "Credenciales incorrectas.");
            return "login";
        }
    }

    
    @GetMapping("/menu")
    public String menuAgente(HttpSession session, Model model) {
        String agente = (String) session.getAttribute("usuarioLogueado");
        if (agente == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", agente);
        return "menu"; 
    }

    
    @GetMapping("/admin/menu")
    public String menuAdmin(HttpSession session, Model model) {
        String admin = (String) session.getAttribute("adminLogueado");
        if (admin == null) {
            return "redirect:/login";
        }
        model.addAttribute("adminUsuario", admin);
        return "menuAdmin"; 
    }

    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
