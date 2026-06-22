package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.boletos.entity.Reserva;
import com.boletos.service.ReservaService;
import com.boletos.service.VueloService;
import com.boletos.repository.ClienteRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/reserva/mantener")
public class ReservaController {

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private VueloService vueloService;

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public String listarReservas(Model model) {
        model.addAttribute("listaReservas", reservaService.listarTodas());
        return "reservas/mantenimiento_reservas";
    }

    @GetMapping("/nuevo")
    public String formularioNuevaReserva(Model model) {
        Reserva nuevaReserva = new Reserva();
        nuevaReserva.setFechaReserva(LocalDateTime.now());
        nuevaReserva.setTotalPagar(BigDecimal.ZERO); 
        
        model.addAttribute("reserva", nuevaReserva);
        model.addAttribute("listaClientes", clienteRepository.findAll());
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        return "reservas/form_reserva";
    }

    @PostMapping("/guardar")
    public String guardarReserva(@ModelAttribute("reserva") Reserva reserva) {
        if (reserva.getEstado() == null || reserva.getEstado().isEmpty()) {
            reserva.setEstado("PENDIENTE");
        }
        if (reserva.getFechaReserva() == null) {
            reserva.setFechaReserva(LocalDateTime.now());
        }
        if (reserva.getTotalPagar() == null) {
            reserva.setTotalPagar(BigDecimal.ZERO);
        }
        reservaService.guardar(reserva);
        return "redirect:/reserva/mantener";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditarReserva(@PathVariable("id") int id, Model model) {
        model.addAttribute("reserva", reservaService.buscarPorId(id));
        model.addAttribute("listaClientes", clienteRepository.findAll());
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        return "reservas/form_reserva";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarReserva(@PathVariable("id") int id) {
        reservaService.eliminar(id);
        return "redirect:/reserva/mantener";
    }
    @GetMapping("/consultar")
    public String pantallaConsulta(Model model) {
        model.addAttribute("listaReservas", reservaService.listarTodas());
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "reservas/consulta_reservas"; 
    }

    
    @PostMapping("/consultar/buscar")
    public String filtrarReservas(@org.springframework.web.bind.annotation.RequestParam("idCliente") int idCliente, Model model) {
        if (idCliente == 0) {
            
            model.addAttribute("listaReservas", reservaService.listarTodas());
        } else {
           
            model.addAttribute("listaReservas", reservaService.listarPorCliente(idCliente));
            model.addAttribute("clienteSeleccionado", idCliente);
        }
        model.addAttribute("listaClientes", clienteRepository.findAll());
        return "reservas/consulta_reservas";
    }
}