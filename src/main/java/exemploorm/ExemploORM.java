package br.edu.ifrs.veranopolis.exemploorm;

import org.hibernate.Session;
import java.time.LocalDate;
import java.util.List;

public class ExemploORM {

    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();

        try {
            // cria usuario e veiculo
            Usuario u = new Usuario("Maria", "maria@example.com", "+5511999888777");
            Veiculo v = new Veiculo("ABC-1234", "Fiat", "Uno", 2018, "Branco");

            session.persist(u);
            session.persist(v);

            // cria aluguel
            Aluguel a = new Aluguel(LocalDate.now(), LocalDate.now().plusDays(5), "EM_ANDAMENTO", 45000, null);
            a.setUsuario(u);
            a.setVeiculo(v);

            // manter coleções em memória (opcional)
            u.getAlugueis().add(a);
            v.getAlugueis().add(a);

            session.persist(a);

            session.getTransaction().commit();

            // consulta HQL: todos os aluguéis de Maria
            List<Aluguel> alugueis = session.createQuery(
                            "from Aluguel a join fetch a.usuario u where u.nome = :nome", Aluguel.class)
                    .setParameter("nome", "Maria")
                    .list();

            System.out.println("\n=== RESULTADO DA CONSULTA ===");
            for (Aluguel al : alugueis) {
                System.out.println("Aluguel id=" + al.getId() + " | usuario=" + al.getUsuario().getNome() +
                        " | veiculo=" + al.getVeiculo().getModelo() + " | status=" + al.getStatus());
            }

        } catch (Exception e) {
            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}