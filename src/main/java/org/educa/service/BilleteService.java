package org.educa.service;

import org.educa.entity.BilleteEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Period;

public class BilleteService {
    private final VueloService vueloService = new VueloService();

    /**
     * Calcular precio
     * Calcula el precio del billete considerando descuentos
     * @param billete     billete a calcular
     * @param numReservas numero a considerar para descuento
     */
    public void calculatePrecio(BilleteEntity billete, int numReservas) {
        BigDecimal base = vueloService.getPrecioBase(billete.getVuelo());
        BigDecimal suplemento = billete.getAsiento().getSuplemento();
        BigDecimal precioFinal = base.add(suplemento);

        int edad = Period.between(billete.getPasajero().getFecNac(),
                billete.getVuelo().getFecSalida().toLocalDate()).getYears();
        if (edad < 12) {
            precioFinal = precioFinal.subtract(precioFinal.multiply(new BigDecimal("0.20")));
        }
        if (numReservas > 3) {
            precioFinal = precioFinal.subtract(precioFinal.multiply(new BigDecimal("0.10")));
        }
        BigDecimal precioRedondeado = precioFinal.setScale(2, RoundingMode.HALF_UP);
        billete.setPrecio(precioRedondeado);
    }
}
