package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.EstadoVuelo;
import org.educa.entity.VueloEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class VueloDAOImpl implements VueloDAO {
    @Override
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            session.beginTransaction();
            String hql = """
                    SELECT DISTINCT v FROM VueloEntity v
                    JOIN FETCH v.origen JOIN FETCH v.destino JOIN FETCH v.avion
                    LEFT JOIN FETCH v.tripulacion
                    WHERE v.origen = :origen AND v.estado <> :cancelado
                    ORDER BY v.fecSalida
                    """;
            Query<VueloEntity> query = session.createQuery(hql, VueloEntity.class)
                    .setReadOnly(true)
                    .setParameter("origen", origen)
                    .setParameter("cancelado", EstadoVuelo.CANCELADO);

            List<VueloEntity> vuelos = query.getResultList();
            if (vuelos != null) {
                for (VueloEntity vuelo : vuelos) {
                    Hibernate.initialize(vuelo.getOrigen());
                    Hibernate.initialize(vuelo.getDestino());
                    Hibernate.initialize(vuelo.getAvion());
                    Hibernate.initialize(vuelo.getTripulacion());
                }
            }
            session.getTransaction().commit();
            return vuelos;
        }
    }
}
