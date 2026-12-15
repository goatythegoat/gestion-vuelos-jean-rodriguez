package org.educa.service;

import org.educa.dao.AeropuertoDAO;
import org.educa.dao.AeropuertoDAOImpl;
import org.educa.entity.AeropuertoEntity;

import java.util.List;

public class AeropuertoService {
    private final AeropuertoDAO aeropuertoDAO = new AeropuertoDAOImpl();

    /**
     * Buscar aeropuertos
     * Obtiene los aeropuertos disponibles para la reserva
     * @return {@link List<AeropuertoEntity>}
     */
    public List<AeropuertoEntity> findAll() {
        return aeropuertoDAO.findAeropuertos();
    }
}
