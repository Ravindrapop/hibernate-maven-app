package com.example;

import com.example.model.User;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class App {
    public static void main(String[] args) {
     //   User user1 = new User("Ravi", "ravi@example.com");
    //    User user2 = new User("Ram", "Ram@example.com");

     //   saveUser(user1);
     //   saveUser(user2);

   //     List<User> users = getUsers();
    //    System.out.println("All Users: " + users);

 //       user1.setName("Ravindra");
  //      updateUser(user1);

  //      deleteUser(user2.getId());
    	
    	getUser(5);
    }

    private static void saveUser(User user) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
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
    
    private static void getUser(int id) {
    	try(Session session = HibernateUtil.getSessionFactory().openSession()){
    	User user =	session.load(User.class, new Integer(id));
    	
    	System.out.println(user.getId()+" "+user.getName()+" "+user.getEmail());
    	}
    }
    
    
}
