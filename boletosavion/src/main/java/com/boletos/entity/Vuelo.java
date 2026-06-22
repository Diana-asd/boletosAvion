package com.boletos.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "tb_vuelo") 
public class Vuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vuelo")
    private int idVuelo;

    @Column(name = "codigo_vuelo", length = 50)
    private String codigoVuelo;

    
    @ManyToOne
    @JoinColumn(name = "id_ruta")
    private Ruta ruta;

    
    @ManyToOne
    @JoinColumn(name = "id_avion")
    private Avion avion;

    @Column(name = "fecha_salida")
    private LocalDate fechaSalida;

    @Column(name = "hora_salida")
    private LocalTime horaSalida;

    @Column(name = "fecha_llegada")
    private LocalDate fechaLlegada;

    @Column(name = "hora_llegada")
    private LocalTime horaLlegada;

    @Column(name = "asientos_disponibles")
    private int seatsDisponibles;
    @Column(name = "estado", length = 50)
    private String estado;

    

    public int getIdVuelo() { return idVuelo; }
    public void setIdVuelo(int idVuelo) { this.idVuelo = idVuelo; }

    public String getCodigoVuelo() { return codigoVuelo; }
    public void setCodigoVuelo(String codigoVuelo) { this.codigoVuelo = codigoVuelo; }

    public Ruta getRuta() { return ruta; }
    public void setRuta(Ruta ruta) { this.ruta = ruta; }

    public Avion getAvion() { return avion; }
    public void setAvion(Avion avion) { this.avion = avion; }

    public LocalDate getFechaSalida() { return fechaSalida; }
    public void setFechaSalida(LocalDate fechaSalida) { this.fechaSalida = fechaSalida; }

    public LocalTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalTime horaSalida) { this.horaSalida = horaSalida; }

    public LocalDate getFechaLlegada() { return fechaLlegada; }
    public void setFechaLlegada(LocalDate fechaLlegada) { this.fechaLlegada = fechaLlegada; }

    public LocalTime getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(LocalTime horaLlegada) { this.horaLlegada = horaLlegada; }

    public int getSeatsDisponibles() { return seatsDisponibles; }
    public void setSeatsDisponibles(int seatsDisponibles) { this.seatsDisponibles = seatsDisponibles; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}