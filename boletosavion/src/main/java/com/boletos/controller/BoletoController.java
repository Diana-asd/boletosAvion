package com.boletos.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.boletos.entity.Boleto;
import com.boletos.repository.BoletoRepository;
import com.boletos.service.ReservaService;
import com.boletos.service.VueloService;
import com.boletos.repository.AsientoRepository; // Asegúrate de tener este repo para listar asientos

@Controller
@RequestMapping("/boleto")
public class BoletoController {

    @Autowired
    private BoletoRepository boletoRepository;

    @Autowired
    private ReservaService reservaService;

    @Autowired
    private VueloService vueloService;

    @Autowired
    private AsientoRepository asientoRepository;

    @GetMapping("/comprar")
    public String formularioComprar(Model model) {
        model.addAttribute("boleto", new Boleto());
        model.addAttribute("listaReservas", reservaService.listarTodas());
        model.addAttribute("listaVuelos", vueloService.listarTodos());
        model.addAttribute("listaAsientos", asientoRepository.findAll());
        return "transacciones/form_comprar_boleto"; 
    }

    @PostMapping("/guardar")
    public String procesarCompra(@ModelAttribute("boleto") Boleto boleto) {
        
        boletoRepository.spComprarBoleto(
            boleto.getIdReserva(),
            boleto.getIdVuelo(),
            boleto.getIdAsiento(),
            boleto.getPasajeroNombre(),
            boleto.getPasajeroDocumento(),
            boleto.getPrecioFinal()
        );
        
        return "redirect:/reserva/mantener";
    }
    @GetMapping("/obtener-precio/{idVuelo}/{clase}")
    @ResponseBody
    public java.math.BigDecimal obtenerPrecioVuelo(
            @PathVariable("idVuelo") int idVuelo,
            @PathVariable("clase") String clase) {
        
        
        double precioBase = 150.00;
        switch (idVuelo) {
            case 1:  precioBase = 200.00; break;
            case 2:  precioBase = 350.00; break;
            case 3:  precioBase = 500.00; break;
        }

        
        
        String claseUpper = clase.toUpperCase();
        if (claseUpper.contains("PRIMERA") || claseUpper.contains("FIRST")) {
            precioBase += 250.00; 
        } else if (claseUpper.contains("EJECUTIVA") || claseUpper.contains("BUSINESS")) {
            precioBase += 120.00; 
        }
        

        return new java.math.BigDecimal(precioBase);
    }
}