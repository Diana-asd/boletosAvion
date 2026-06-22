package com.boletos.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import com.boletos.entity.Boleto;
import java.math.BigDecimal;

public interface BoletoRepository extends JpaRepository<Boleto, Integer> {

    
    @Procedure(procedureName = "sp_comprar_boleto")
    void spComprarBoleto(
        @Param("p_reserva") int idReserva,
        @Param("p_vuelo") int idVuelo,
        @Param("p_asiento") int idAsiento,
        @Param("p_nombre_pasajero") String nombre,
        @Param("p_doc_pasajero") String documento,
        @Param("p_precio") BigDecimal precio
    );
}