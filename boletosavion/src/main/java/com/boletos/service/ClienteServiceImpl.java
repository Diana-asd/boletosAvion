package com.boletos.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boletos.entity.Cliente;
import com.boletos.repository.ClienteRepository;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(int id) {
        return clienteRepository.findById(id).orElse(new Cliente());
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        // Asignamos valores por defecto si es un registro nuevo (idCliente == 0)
        if (cliente.getIdCliente() == 0) {
            cliente.setFechaRegistro(new java.sql.Timestamp(System.currentTimeMillis()));
            cliente.setEstado("ACTIVO");
        } else {
            // Si es edición, recuperamos los datos de auditoría originales para que no se borren
            Cliente existente = clienteRepository.findById(cliente.getIdCliente()).orElse(null);
            if (existente != null) {
                cliente.setFechaRegistro(existente.getFechaRegistro());
                if (cliente.getEstado() == null) {
                    cliente.setEstado(existente.getEstado());
                }
            }
        }
        return clienteRepository.save(cliente);
    }

    @Override
    public void eliminar(int id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public List<Cliente> consultarPorPasaporteDni(String pasaporteDni) {
        return clienteRepository.findByPasaporteDni(pasaporteDni);
    }
}