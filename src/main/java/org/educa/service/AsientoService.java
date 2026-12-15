package org.educa.service;

import org.educa.dao.AsientoDAO;
import org.educa.dao.AsientoDAOImpl;
import org.educa.entity.AsientoEntity;
import org.educa.entity.ClaseAsiento;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AsientoService {
    private final AsientoDAO asientoDAO = new AsientoDAOImpl();

    /**
     * Encontrar asientos
     * Encuentra los asientos disponibles para reservar en el vuelo
     * @param vuelo vuelo a buscar asientos
     * @return {@link List<AsientoEntity>}
     */
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
        List<AsientoEntity> asientos = asientoDAO.findDisponibles(vuelo);
        //TURISTA, PREMIUM_ECONOMY, BUSINESS, FIRST

        Map<ClaseAsiento, BigDecimal> opciones = new HashMap<>();
        opciones.put(ClaseAsiento.TURISTA, BigDecimal.valueOf(0));
        opciones.put(ClaseAsiento.PREMIUM_ECONOMY, BigDecimal.valueOf(35));
        opciones.put(ClaseAsiento.BUSINESS, BigDecimal.valueOf(120));
        opciones.put(ClaseAsiento.FIRST, BigDecimal.valueOf(250));

        for (AsientoEntity asiento : asientos) {
            asiento.setSuplemento(opciones.get(asiento.getClase()));
        }
        return asientos;
    }
}
