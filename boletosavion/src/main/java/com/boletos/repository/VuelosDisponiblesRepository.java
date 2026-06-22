package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.VuelosDisponibles;

public interface VuelosDisponiblesRepository extends JpaRepository<VuelosDisponibles, String> {
    
}