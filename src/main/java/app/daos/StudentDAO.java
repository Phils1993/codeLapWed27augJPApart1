package app.daos;

import app.entities.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class StudentDAO {

    private final EntityManagerFactory emf;

    public StudentDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Student createStudents(Student student) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
            return student;
        } catch (Exception e) {
            throw new RuntimeException(" No Student created",e);
        }
    }

    public Optional<Student> findById(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            Student student = em.find(Student.class, id);
            em.getTransaction().begin();
            em.getTransaction().commit();
            return Optional.ofNullable(student);

        }
    }

    public List<Student> findAllStudents() {
        try (EntityManager em = emf.createEntityManager()) {
            return em.createQuery("SELECT s FROM Student s", Student.class).getResultList().stream().toList();
        } catch (Exception e) {
            throw new RuntimeException(" No Student found",e);
        }
    }
    public Student updateStudent(Student student) {
        try (EntityManager em = emf.createEntityManager()) {
            em.getTransaction().begin();
            Student updatedStudent = em.merge(student); // merge returns the managed entity
            em.getTransaction().commit();
            return updatedStudent;
        } catch (Exception e) {
            throw new RuntimeException("Update failed", e);
        }
    }

    public boolean deleteStudent(Integer id) {
        try (EntityManager em = emf.createEntityManager()) {
            Student student = em.find(Student.class, id);
            em.getTransaction().begin();
            em.remove(student);
            em.getTransaction().commit();
        }
        return false;
    }
}
