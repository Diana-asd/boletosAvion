package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.Vuelo;
import java.util.List;

public interface VueloRepository extends JpaRepository<Vuelo, Integer> {
    
    List<Vuelo> findByRutaIdRuta(int idRuta);
}