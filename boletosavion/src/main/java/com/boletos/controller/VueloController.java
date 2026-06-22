package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.boletos.entity.Vuelo;
import com.boletos.service.VueloService;
import com.boletos.repository.RutaRepository;
import com.boletos.repository.AvionRepository;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/vuelo/mantener")
public class VueloController {

    @Autowired
    private VueloService vueloService;
    
    @Autowired
    private RutaRepository rutaRepository;
    
    @Autowired
    private AvionRepository avionRepository;

    
    @GetMapping
    public String listarVuelos(Model model) {
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        return "vuelos/mantenimiento_vuelos";
    }

   
    @GetMapping("/nuevo")
    public String formularioNuevoVuelo(Model model) {
        Vuelo nuevoVuelo = new Vuelo();
        
        nuevoVuelo.setFechaSalida(LocalDate.now());
        nuevoVuelo.setFechaLlegada(LocalDate.now());
        nuevoVuelo.setHoraSalida(LocalTime.of(12, 0));
        nuevoVuelo.setHoraLlegada(LocalTime.of(14, 0));
        
        model.addAttribute("vuelo", nuevoVuelo);
        model.addAttribute("listaRutas", rutaRepository.findAll());
        model.addAttribute("listaAviones", avionRepository.findAll());
        return "vuelos/form_vuelo"; 
    }

    
    @PostMapping("/guardar")
    public String guardarVuelo(@ModelAttribute("vuelo") Vuelo vuelo) {
        if (vuelo.getEstado() == null || vuelo.getEstado().isEmpty()) {
            vuelo.setEstado("PROGRAMADO");
        }
        vueloService.guardar(vuelo);
        return "redirect:/vuelo/mantener"; 
    }

    
    @GetMapping("/editar/{id}")
    public String formularioEditarVuelo(@PathVariable("id") int id, Model model) {
        model.addAttribute("vuelo", vueloService.buscarPorId(id));
        model.addAttribute("listaRutas", rutaRepository.findAll());
        model.addAttribute("listaAviones", avionRepository.findAll());
        return "vuelos/form_vuelo"; 
    }

    
    @GetMapping("/eliminar/{id}")
    public String eliminarVuelo(@PathVariable("id") int id) {
        vueloService.eliminar(id);
        return "redirect:/vuelo/mantener"; 
    }

   
    @GetMapping("/consultar")
    public String pantallaConsulta(Model model) {
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        model.addAttribute("listaRutas", rutaRepository.findAll());
        return "vuelos/consulta_vuelos"; 
    }

    
    @PostMapping("/consultar/buscar")
    public String filtrarVuelos(@RequestParam("idRuta") int idRuta, Model model) {
        if (idRuta == 0) {
            
            model.addAttribute("listaVuelos", vueloService.listarTodos());
        } else {
           
            model.addAttribute("listaVuelos", vueloService.listarPorRuta(idRuta));
            model.addAttribute("rutaSeleccionada", idRuta);
        }
        model.addAttribute("listaRutas", rutaRepository.findAll());
        return "vuelos/consulta_vuelos";
    }
}