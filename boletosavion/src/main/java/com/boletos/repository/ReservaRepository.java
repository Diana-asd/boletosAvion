package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.Reserva;
import java.util.List;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    
    List<Reserva> findByClienteIdCliente(int idCliente);
}