package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.hibernate.Session;

import java.util.List;

public class AeropuertoDAOImpl implements AeropuertoDAO {
    @Override
    public List<AeropuertoEntity> findAeropuertos() {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            session.beginTransaction();
            String hql = "FROM AeropuertoEntity";
            List<AeropuertoEntity> aeropuertos = session.createQuery(hql, AeropuertoEntity.class)
                    .setReadOnly(true)
                    .getResultList();
            session.getTransaction().commit();
            return aeropuertos;
        }
    }
}
