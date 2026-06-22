package com.boletos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.boletos.entity.Reserva;
import com.boletos.repository.ReservaRepository;
import java.util.List;

@Service
public class ReservaServiceImpl implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Override
    public List<Reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    @Override
    public void guardar(Reserva reserva) {
        reservaRepository.save(reserva);
    }

    @Override
    public Reserva buscarPorId(int id) {
        return reservaRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(int id) {
        reservaRepository.deleteById(id);
    }
    
    @Override
    public List<Reserva> listarPorCliente(int idCliente) {
        return reservaRepository.findByClienteIdCliente(idCliente);
    }
}