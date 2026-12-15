package org.educa.dao;

import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public interface VueloDAO {
    /**
     * Buscar aeropuertos
     * Encuentra por el aeropuerto de origen los vuelos disponibles para realizar una reserva
     *
     * @param origen aeropuerto a usar de referencia
     * @return {@link List<VueloEntity>}
     */
    List<VueloEntity> findByOrigen(AeropuertoEntity origen);
}
