package com.boletos.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.boletos.entity.Boleto;
import com.boletos.repository.BoletoRepository;

@Service
public class BoletoServiceImpl implements BoletoService {

    @Autowired
    private BoletoRepository boletoRepository;

    @Override
    public List<Boleto> listarTodos() {
        return boletoRepository.findAll();
    }

    @Override
    public Boleto buscarPorId(int id) {
        return boletoRepository.findById(id).orElse(null);
    }

    @Override
    public Boleto guardar(Boleto boleto) {
        return boletoRepository.save(boleto);
    }
}