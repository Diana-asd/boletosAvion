package com.boletos.entity;

import java.time.LocalTime;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_ruta")

public class Ruta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_ruta")
	private int idRuta;
	
	@ManyToOne
	@JoinColumn(name = "id_aeropuerto_origen", nullable = false)
	private Aeropuerto aeropuertoOrigen;
	
	
	@ManyToOne
	@JoinColumn(name = "id_aeropuerto_destino", nullable = false)
	private Aeropuerto aeropuertoDestino;
	
	@Column(name = "duracion_estimada", nullable = false)
	private LocalTime duracionEstimada;
	
	@Column(name = "precio_base", nullable = false)
	private double precioBase;
	
	@Column(name = "estado", nullable = false, length = 20)
	private String estado;

	public Ruta() {
		super();
	}

	public int getIdRuta() {
		return idRuta;
	}

	public void setIdRuta(int idRuta) {
		this.idRuta = idRuta;
	}

	public Aeropuerto getAeropuertoOrigen() {
		return aeropuertoOrigen;
	}

	public void setAeropuertoOrigen(Aeropuerto aeropuertoOrigen) {
		this.aeropuertoOrigen = aeropuertoOrigen;
	}

	public Aeropuerto getAeropuertoDestino() {
		return aeropuertoDestino;
	}

	public void setAeropuertoDestino(Aeropuerto aeropuertoDestino) {
		this.aeropuertoDestino = aeropuertoDestino;
	}

	public LocalTime getDuracionEstimada() {
		return duracionEstimada;
	}

	public void setDuracionEstimada(LocalTime duracionEstimada) {
		this.duracionEstimada = duracionEstimada;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	
}
