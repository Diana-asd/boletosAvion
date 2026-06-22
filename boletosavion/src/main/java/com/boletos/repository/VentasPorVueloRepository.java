package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.VentasPorVuelo;

public interface VentasPorVueloRepository extends JpaRepository<VentasPorVuelo, String> {
  
}