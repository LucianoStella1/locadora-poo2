package br.edu.ifrs.veranopolis.exemploorm;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import java.time.LocalDate;
import java.util.List;

public class LocadoraService {

    public void salvarUsuario(Usuario usuario) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(usuario);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public void salvarVeiculo(Veiculo veiculo) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(veiculo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public void salvarAluguel(Aluguel aluguel) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            session.persist(aluguel);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }

    public List<Usuario> listarUsuarios() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Usuario", Usuario.class).list();
        } finally {
            session.close();
        }
    }

    public List<Veiculo> listarVeiculos() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Veiculo", Veiculo.class).list();
        } finally {
            session.close();
        }
    }

    public List<Aluguel> listarAlugueis() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            return session.createQuery("from Aluguel a join fetch a.usuario join fetch a.veiculo", Aluguel.class).list();
        } finally {
            session.close();
        }
    }

    public List<Veiculo> listarVeiculosDisponiveis() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            Query<Veiculo> query = session.createQuery(
                    "from Veiculo v where v.id not in " +
                            "(select a.veiculo.id from Aluguel a where a.status = 'ABERTO')",
                    Veiculo.class
            );
            return query.list();
        } finally {
            session.close();
        }
    }

    public void fecharAluguel(Long aluguelId, Integer quilometragemFinal) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        try {
            transaction = session.beginTransaction();
            Aluguel aluguel = session.find(Aluguel.class, aluguelId);
            if (aluguel != null) {
                aluguel.setQuilometragemFinal(quilometragemFinal);
                aluguel.setStatus("FECHADO");
                aluguel.setDataFim(LocalDate.now());
                session.merge(aluguel);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            session.close();
        }
    }
}