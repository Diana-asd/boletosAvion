package com.boletos.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.boletos.entity.Vuelo;
import com.boletos.repository.VueloRepository;
import com.boletos.service.VueloService; 

import java.util.List;
import java.util.stream.Collectors; 

@Service
public class VueloServiceImpl implements VueloService {

	@Autowired
	private VueloRepository vueloRepository;

	@Override
	public List<Vuelo> listarTodos() {
		return vueloRepository.findAll();
	}

	@Override
	public void guardar(Vuelo vuelo) {
		vueloRepository.save(vuelo);
	}

	@Override
	public Vuelo buscarPorId(int id) {
		return vueloRepository.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		vueloRepository.deleteById(id);
	}

	
	@Override
	public List<Vuelo> listarPorRuta(int idRuta) {
		return vueloRepository.findAll().stream()
				.filter(v -> v != null && v.getRuta() != null && v.getRuta().getIdRuta() == idRuta)
				.collect(Collectors.toList());
	}
}