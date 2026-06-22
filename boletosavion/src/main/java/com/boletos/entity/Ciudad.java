package com.boletos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
	@Table(name = "tb_ciudad")
	public class Ciudad {
		
		@Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		@Column(name = "id_ciudad")
		private int idCiudad;
		
		@Column(name = "nombre", nullable = false, length = 100)
		private String nombre;
		
		@Column(name = "pais", nullable = false, length = 100)
		private String pais;
		
		@Column(name = "estado", nullable = false, length = 20)
		private String estado;

		public Ciudad() {
			super();
		}

		public int getIdCiudad() {
			return idCiudad;
		}

		public void setIdCiudad(int idCiudad) {
			this.idCiudad = idCiudad;
		}

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getPais() {
			return pais;
		}

		public void setPais(String pais) {
			this.pais = pais;
		}

		public String getEstado() {
			return estado;
		}

		public void setEstado(String estado) {
			this.estado = estado;
		}
		
		
	
	
}

