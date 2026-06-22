package com.boletos.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "vw_ventas_por_vuelo") 
public class VentasPorVuelo {

    @Id
    @Column(name = "codigo_vuelo")
    private String codigoVuelo;

    @Column(name = "cantidad_boletos")
    private long cantidadBoletos;

    @Column(name = "total_vendido")
    private BigDecimal totalVendido;

    public VentasPorVuelo() {}

    public String getCodigoVuelo() { return codigoVuelo; }
    public void setCodigoVuelo(String codigoVuelo) { this.codigoVuelo = codigoVuelo; }

    public long getCantidadBoletos() { return cantidadBoletos; }
    public void setCantidadBoletos(long cantidadBoletos) { this.cantidadBoletos = cantidadBoletos; }

    public BigDecimal getTotalVendido() { return totalVendido; }
    public void setTotalVendido(BigDecimal totalVendido) { this.totalVendido = totalVendido; }
}