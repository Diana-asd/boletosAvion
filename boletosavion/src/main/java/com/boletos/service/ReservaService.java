package com.boletos.service;

import java.util.List;
import com.boletos.entity.Reserva;

public interface ReservaService {
    List<Reserva> listarTodas();
    void guardar(Reserva reserva);
    Reserva buscarPorId(int id);
    void eliminar(int id);
    
    List<Reserva> listarPorCliente(int idCliente);
}