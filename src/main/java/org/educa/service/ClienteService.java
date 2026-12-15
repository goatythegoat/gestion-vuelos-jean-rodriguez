package org.educa.service;

import org.educa.dao.ClienteDAO;
import org.educa.dao.ClienteDAOImpl;
import org.educa.entity.ClienteEntity;

public class ClienteService {
    private final ClienteDAO clienteDAO = new ClienteDAOImpl();

    /**
     * Buscas clientes
     * encuentra por dni el cliente solicitado
     * @param dni dni a buscar
     * @return {@link ClienteEntity}
     */
    public ClienteEntity findByDNI(String dni) {
        return clienteDAO.findByDNI(dni);
    }

    /**
     * guardar cliente
     * En caso de no existir, se guarda el cliente con sus datos personales
     * @param cliente cliente a guardar
     */
    public void saveCliente(ClienteEntity cliente) {
        clienteDAO.saveCliente(cliente);
    }
}
