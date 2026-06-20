package com.example.BookDemo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class BookDao {

    private static SessionFactory factory = new Configuration().configure().buildSessionFactory();

    private Session getSession() {
        return factory.openSession();
    }

    // Insert
    public void insert(Book b) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.persist(b);

        tx.commit();
        session.close();
    }

    // Find By Id
    public Book findById(int id) {
        Session session = getSession();
        Book book=session.find(Book.class,id);
        session.close();
        return book;
    }

    // Find All
    public List<Book> findAll() {
        Session session = getSession();

        List<Book> books = session
                .createQuery("from Books", Book.class)
                .list();

        session.close();
        return books;
    }
    // Update
    public void update(Book b) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();

        session.merge(b);

        tx.commit();
        session.close();
    }
    
    // Delete
    public void delete(int id) {
        Session session = getSession();
        Transaction tx = session.beginTransaction();
       Book book=session.find(Book.class,id);
          if (book != null){
            session.remove(book);
        }
        tx.commit();
        session.close();
    }
}


