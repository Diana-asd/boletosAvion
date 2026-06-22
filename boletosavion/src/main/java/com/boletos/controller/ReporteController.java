package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.boletos.repository.VentasPorVueloRepository;
import com.boletos.repository.VuelosDisponiblesRepository; // Importar nuevo repositorio

@Controller
@RequestMapping("/reporte")
public class ReporteController {

    @Autowired
    private VentasPorVueloRepository ventasPorVueloRepository;

    @Autowired
    private VuelosDisponiblesRepository vuelosDisponiblesRepository; 

    @GetMapping("ventas")
    public String reporteVentas(Model model) {
        model.addAttribute("listaVentas", ventasPorVueloRepository.findAll());
        return "reportes/reporte_ventas";
    }

    
    @GetMapping("/asientos")
    public String reporteAsientos(Model model) {
        model.addAttribute("listaDisponibilidad", vuelosDisponiblesRepository.findAll());
        return "reportes/reporte_asientos"; 
    }
}