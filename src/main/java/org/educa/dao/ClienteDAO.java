package org.educa.dao;

import org.educa.entity.ClienteEntity;

public interface ClienteDAO {
    /**
     * Buscas clientes
     * encuentra por dni el cliente solicitado
     *
     * @param dni dni a utilizar
     * @return {@link ClienteEntity}
     */
    ClienteEntity findByDNI(String dni);

    /**
     * guardar cliente
     * En caso de no existir, se guarda el cliente con sus datos personales
     *
     * @param cliente cliente a guardar
     */
    void saveCliente(ClienteEntity cliente);
}
