package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Integer> {
}