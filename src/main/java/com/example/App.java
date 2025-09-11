package com.example;

import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class App {
    public static void main(String[] args) {
        User user1 = new User("Ravi", "ravi@example.com");
        User user2 = new User("Aman", "aman@example.com");

        saveUser(user1);
        saveUser(user2);

        List<User> users = getUsers();
        System.out.println("All Users: " + users);

        // Demo: find by email
        User found = getUserByEmail("ravi@example.com");
        System.out.println("Found by email: " + found);

        user1.setName("Ravindra");
        updateUser(user1);

        deleteUser(user2.getId());
    }

    private static void saveUser(User user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // App-level uniqueness check for email
            User existing = session.createQuery(
                    "from User u where u.email = :email", User.class)
                .setParameter("email", user.getEmail())
                .setMaxResults(1)
                .uniqueResult();

            if (existing != null) {
                throw new IllegalStateException("Email already exists: " + user.getEmail());
            }

            tx = session.beginTransaction();
            session.save(user);
            tx.commit();
            System.out.println("Saved: " + user);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    private static List<User> getUsers() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from User", User.class).list();
        }
    }

    private static void updateUser(User user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.update(user);
            tx.commit();
            System.out.println("Updated: " + user);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    private static void deleteUser(int id) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
                System.out.println("Deleted: " + user);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    private static User getUserByEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "from User u where u.email = :email", User.class)
                .setParameter("email", email)
                .setMaxResults(1)
                .uniqueResult();
        }
    }
}
