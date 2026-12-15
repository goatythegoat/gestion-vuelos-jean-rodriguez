package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class AsientoDAOImpl implements AsientoDAO {
    @Override
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            session.beginTransaction();
            String hql = """
                    SELECT a
                    FROM AsientoEntity a
                    WHERE a.avion.idAvion = (
                        SELECT v.avion.idAvion
                        FROM VueloEntity v
                        WHERE v = :vuelo
                    )
                      AND a.idAsiento NOT IN (
                          SELECT b.asiento.idAsiento
                          FROM BilleteEntity b
                          WHERE b.vuelo = :vuelo
                      )
                    """;
            Query<AsientoEntity> query = session.createQuery(hql, AsientoEntity.class);
            query.setParameter("vuelo", vuelo);
            session.getTransaction().commit();
            return query.getResultList();
        }
    }
}
