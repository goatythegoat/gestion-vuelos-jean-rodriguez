package org.educa.dao;

import org.educa.entity.ReservaEntity;

public interface ReservaDAO {
    /**
     * Salvar reserva
     * Guarda la reserva programada por el cliente
     *
     * @param reserva reserva creada
     */
    void save(ReservaEntity reserva);
}
