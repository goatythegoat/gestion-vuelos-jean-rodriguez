package org.educa.service;

import org.educa.dao.ReservaDAO;
import org.educa.dao.ReservaDAOImpl;
import org.educa.entity.BilleteEntity;
import org.educa.entity.EstadoReserva;
import org.educa.entity.PasajeroEntity;
import org.educa.entity.ReservaEntity;
import org.educa.util.ReservaUtils;

import java.time.LocalDateTime;

public class ReservaService {
    private final ReservaDAO reservaDAO = new ReservaDAOImpl();

    /**
     * Salvar reserva
     * Guarda la reserva programada por el cliente
     * @param reserva reserva creada
     */
    public void save(ReservaEntity reserva) {
        reserva.setCodReserva(ReservaUtils.generarCodigoReserva());
        reserva.setFecReserva(LocalDateTime.now());
        reserva.setEstado(EstadoReserva.CONFIRMADA);

        for (PasajeroEntity pasajero : reserva.getPasajeros()) {
            pasajero.setReserva(reserva);
            if (pasajero.getBilletes() != null) {
                for (BilleteEntity billete : pasajero.getBilletes()) {
                    billete.setPasajero(pasajero);
                }
            }
        }

        reservaDAO.save(reserva);
    }

}
