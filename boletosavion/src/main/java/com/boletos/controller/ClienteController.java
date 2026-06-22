package com.boletos.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.boletos.entity.Cliente;
import com.boletos.service.ClienteService;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping("/mantener") 
    public String listarClientes(Model model) {
        model.addAttribute("listaClientes", clienteService.listarTodos());
        return "clientes/mantenimiento_cliente"; 
    }

    @GetMapping("/nuevo")
    public String nuevoClienteForm(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/form_cliente"; 
    }

    @GetMapping("/editar/{id}")
    public String editarClienteForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("cliente", clienteService.buscarPorId(id));
        return "clientes/form_cliente"; 
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute("cliente") Cliente cliente, RedirectAttributes redirect) {
        clienteService.guardar(cliente);
        redirect.addFlashAttribute("correcto", "Cliente procesado de manera exitosa.");
        return "redirect:/cliente/mantener"; 
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") int id) {
        clienteService.eliminar(id);
        return "redirect:/cliente/mantener"; 
    }

    @GetMapping("/consultar")
    public String pantallaConsulta(@RequestParam(value = "pasaporteDni", required = false) String pasaporteDni, Model model) {
        if (pasaporteDni != null && !pasaporteDni.trim().isEmpty()) {
            model.addAttribute("resultados", clienteService.consultarPorPasaporteDni(pasaporteDni));
            model.addAttribute("dniBuscado", pasaporteDni);
        }
        return "clientes/consulta_cliente"; 
    }
}