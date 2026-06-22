package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.boletos.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    
    Usuario findByUsernameAndEstado(String username, String estado);
}