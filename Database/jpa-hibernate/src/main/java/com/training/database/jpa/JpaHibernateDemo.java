package com.training.database.jpa;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class JpaHibernateDemo {

    public static void main(String[] args) {
        System.out.println("=== Plain Hibernate CRUD Demo ===");

        try {
            Long studentId = createStudent("Alice", "alice@example.com");
            createStudent("Bob", "bob@example.com");
            listStudents("After inserts");
            updateStudentEmail(studentId, "alice.updated@example.com");
            findStudent(studentId);
            deleteStudent(studentId);
            listStudents("After delete");
        } finally {
            HibernateUtil.shutdown();
        }
    }

    private static Long createStudent(String name, String email) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Student student = new Student(name, email);
            session.persist(student);

            transaction.commit();
            System.out.println("Saved: " + student);
            return student.getId();
        } catch (RuntimeException exception) {
            rollback(transaction);
            throw exception;
        }
    }

    private static void updateStudentEmail(Long id, String email) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Student student = session.get(Student.class, id);
            if (student != null) {
                student.setEmail(email);
                transaction.commit();
                System.out.println("Updated: " + student);
                return;
            }

            transaction.commit();
            System.out.println("Student not found for update: " + id);
        } catch (RuntimeException exception) {
            rollback(transaction);
            throw exception;
        }
    }

    private static void findStudent(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Student student = session.get(Student.class, id);
            System.out.println("Find by id: " + student);
        }
    }

    private static void deleteStudent(Long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Student student = session.get(Student.class, id);
            if (student != null) {
                session.remove(student);
                System.out.println("Deleted: " + student);
            } else {
                System.out.println("Student not found for delete: " + id);
            }

            transaction.commit();
        } catch (RuntimeException exception) {
            rollback(transaction);
            throw exception;
        }
    }

    private static void listStudents(String label) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<Student> students = session.createQuery("from Student", Student.class).list();
            System.out.println(label + ": " + students);
        }
    }

    private static void rollback(Transaction transaction) {
        if (transaction != null) {
            transaction.rollback();
        }
    }
}
