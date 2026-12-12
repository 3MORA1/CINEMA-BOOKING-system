package com.mycompany.cinema;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class Cinema {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("com.mycompany_Application_jar_1.0-SNAPSHOTPU");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // 1. إنشاء قاعة
            Hall hall = new Hall();
            hall.setName("Hall 1");
            hall.setSeatingCapacity(120);
            hall.setBranchName("Main Branch");
            em.persist(hall);

            // 2. إنشاء فيلم
            Movie movie = new Movie();
            movie.setTitle("Inception");
            movie.setGenre("Sci-Fi");
            movie.setDuration(148);
            movie.setReleaseYear(2010);
            em.persist(movie);

            // 3. إنشاء حفلة عرض مرتبطة بالقاعة والفيلم
            Screening screening = new Screening();
            screening.setScheduledDate(LocalDate.now());
            screening.setScheduledTime(LocalTime.of(20, 30));
            screening.setHall(hall);
            screening.setMovie(movie);
            em.persist(screening);

            // 4. إنشاء عميل
            Customer customer = new Customer();
            customer.setName("Omar");
            customer.setEmail("omar@example.com");
            customer.setPhone("01000000000");
            em.persist(customer);

            // 5. إنشاء تذكرة مرتبطة بالعميل وحفلة العرض
            Ticket ticket = new Ticket();
            ticket.setTicketPrice(new BigDecimal("150.00"));
            ticket.setPurchaseDate(LocalDate.now());
            ticket.setCustomer(customer);
            ticket.setScreening(screening);
            em.persist(ticket);

            em.getTransaction().commit();
            System.out.println("Database tables created and sample data saved successfully!");
        } catch (Exception ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            ex.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}