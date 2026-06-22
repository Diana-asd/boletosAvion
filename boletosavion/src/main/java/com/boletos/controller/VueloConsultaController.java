package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.boletos.service.VueloService;

@Controller
@RequestMapping("/vuelos/consultas")
public class VueloConsultaController {

    @Autowired
    private VueloService vueloService;

   
    @GetMapping
    public String pantallaConsulta(Model model) {
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        return "vuelos/consulta_vuelos"; 
    }

    
    @GetMapping("/buscar")
    public String buscarVuelos(@RequestParam(value = "codigoVuelo", required = false) String codigoVuelo, Model model) {
        if (codigoVuelo == null || codigoVuelo.trim().isEmpty()) {
            model.addAttribute("listaVuelos", vueloService.listarTodos());
        } else {
            java.util.List<com.boletos.entity.Vuelo> filtrados = vueloService.listarTodos().stream()
                .filter(v -> v.getCodigoVuelo().toLowerCase().contains(codigoVuelo.toLowerCase()))
                .toList();
            model.addAttribute("listaVuelos", filtrados);
            model.addAttribute("codigoVuelo", codigoVuelo);
        }
        return "vuelos/consulta_vuelos";
    }
}