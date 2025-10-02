package com.example.jpademo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@SpringBootApplication
public class JpaDemo {

    public static void main(String[] args) {
        SpringApplication.run(JpaDemo.class, args);
    }
}

@Component
class JpaService implements CommandLineRunner {

    @PersistenceContext
    EntityManager em;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        try {
            UserInfo user = new UserInfo("Amy", "amy2@email.com");

//            em.getTransaction().begin();
            em.persist(user);
//            em.getTransaction().commit();

            System.out.println("User saved with ID: " + user.getId() + " and email: " + user.getEmail());
        } finally {
//            em.close();
        }
    }
}
