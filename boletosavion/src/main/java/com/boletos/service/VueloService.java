package com.boletos.service;

import java.util.List;
import com.boletos.entity.Vuelo;

public interface VueloService {
    
    List<Vuelo> listarTodos();
    void guardar(Vuelo vuelo);
    Vuelo buscarPorId(int id);
    void eliminar(int id);
    
    List<Vuelo> listarPorRuta(int idRuta); 
}