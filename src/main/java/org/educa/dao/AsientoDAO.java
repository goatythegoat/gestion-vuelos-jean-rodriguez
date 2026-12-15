package org.educa.dao;

import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public interface AsientoDAO {
    /**
     * Encontrar asientos
     * Encuentra los asientos disponibles para reservar en el vuelo
     *
     * @param vuelo vuelo seleccionado
     * @return {@link List<AsientoEntity>}
     */
    List<AsientoEntity> findDisponibles(VueloEntity vuelo);
}
