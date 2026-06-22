package com.boletos.service;

import java.util.List;
import com.boletos.entity.Cliente;

public interface ClienteService {
    List<Cliente> listarTodos();
    Cliente buscarPorId(int id);
    Cliente guardar(Cliente cliente);
    void eliminar(int id);
    List<Cliente> consultarPorPasaporteDni(String pasaporteDni);
}