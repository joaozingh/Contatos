package org.MODEL;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import javafx.application.Application;
import org.agenda1.Contato;
import org.agenda1.HelloApplication;

public class Launcher {
    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Contato");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Contato contato = new Contato("João" ,"998765434", "joaoppa@gmail.com");
        em.persist(contato);
        em.getTransaction() .commit();
        em.close();

    }
}
