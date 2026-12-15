package org.educa.service;

import org.educa.dao.VueloDAO;
import org.educa.dao.VueloDAOImpl;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

public class VueloService {
    VueloDAO vueloDAO = new VueloDAOImpl();

    /**
     * Buscar aeropuertos
     * Encuentra por el aeropuerto de origen los vuelos disponibles para realizar una reserva
     * @param origen aeropuerto de referencia para buscar
     * @return {@link List<VueloEntity>}
     */
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
        return vueloDAO.findByOrigen(origen);
    }

    /**
     * Calcular precio
     * obtiene el precio base del vuelo usando su duracion
     * @param vuelo vuelo a sacar precio
     * @return {@link BigDecimal}
     */
    public BigDecimal getPrecioBase(VueloEntity vuelo) {
        LocalDateTime fechaLlegada = vuelo.getFecLlegada();
        LocalDateTime fechaSalida = vuelo.getFecSalida();
        Duration duration = Duration.between(fechaSalida, fechaLlegada);
        BigDecimal minutos = BigDecimal.valueOf(duration.toMinutes());
        return minutos.multiply(BigDecimal.valueOf(0.75));
    }
}
