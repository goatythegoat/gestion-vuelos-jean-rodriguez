package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ReservaEntity;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ReservaDAOImpl implements ReservaDAO {
    @Override
    public void save(ReservaEntity reserva) {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.persist(reserva);
                transaction.commit();
            } catch (RuntimeException e) {
                transaction.rollback();
                throw new IllegalStateException("Error al guardar la reserva", e);
            }
        }
    }
}
