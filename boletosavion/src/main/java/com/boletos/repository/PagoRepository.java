package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boletos.entity.Pago;

public interface PagoRepository extends JpaRepository<Pago, Integer>{

}
