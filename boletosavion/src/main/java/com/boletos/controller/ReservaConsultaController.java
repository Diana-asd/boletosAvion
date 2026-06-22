package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.boletos.service.ReservaService;

@Controller
@RequestMapping("/reservas/consultas")
public class ReservaConsultaController {

    @Autowired
    private ReservaService reservaService;

    
    @GetMapping
    public String pantallaConsulta(Model model) {
        model.addAttribute("listaReservas", reservaService.listarTodas());
        return "reservas/consulta_reservas"; 
    }

   
    @GetMapping("/buscar")
    public String buscarPorEstado(@RequestParam(value = "estado", required = false) String estado, Model model) {
        if (estado == null || estado.trim().isEmpty()) {
            model.addAttribute("listaReservas", reservaService.listarTodas());
        } else {
            java.util.List<com.boletos.entity.Reserva> filtrados = reservaService.listarTodas().stream()
                .filter(r -> r.getEstado().equalsIgnoreCase(estado.trim()))
                .toList();
            model.addAttribute("listaReservas", filtrados);
            model.addAttribute("estadoSeleccionado", estado);
        }
        return "reservas/consulta_reservas";
    }
}