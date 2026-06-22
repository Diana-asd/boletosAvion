package com.boletos.service;

import java.util.List;
import com.boletos.entity.Boleto;

public interface BoletoService {
    List<Boleto> listarTodos();
    Boleto buscarPorId(int id);
    Boleto guardar(Boleto boleto);
}