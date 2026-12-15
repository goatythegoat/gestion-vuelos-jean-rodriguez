package org.educa.dao;

import org.educa.entity.AeropuertoEntity;

import java.util.List;

public interface AeropuertoDAO {
    /**
     * Buscar aeropuertos
     * Obtiene los aeropuertos disponibles para la reserva
     *
     * @return {@link List<AeropuertoEntity>}
     */
    List<AeropuertoEntity> findAeropuertos();
}
