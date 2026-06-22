package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.boletos.entity.Ciudad;

public interface CiudadRepository extends JpaRepository<Ciudad, Integer>{

}
