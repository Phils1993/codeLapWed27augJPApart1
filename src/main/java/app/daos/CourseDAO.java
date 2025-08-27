package app.daos;

import app.entities.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.List;
import java.util.Optional;

public class CourseDAO {
    private final EntityManagerFactory emf;

    public CourseDAO(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public void createCourse(Course course){
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            em.persist(course);
            em.getTransaction().commit();
        }
        catch (Exception e){
            throw new RuntimeException( "No course created ",e);
        }
    }

    public Optional<Course> findCourse(String courseID){
        try(EntityManager em = emf.createEntityManager()){
            Course course = em.find(Course.class, courseID);
            return Optional.ofNullable(course);
        }catch (Exception e){
            throw new RuntimeException( "No course found ",e);
        }
    }

    public List<Course> findAllCourses(){
        try(EntityManager em = emf.createEntityManager()){
            TypedQuery q = em.createQuery("select c FROM Course c", Course.class);
            List<Course> courses = q.getResultList();
            return courses;
        }
        catch (Exception e){
            throw new RuntimeException( "No course found ",e);
        }
    }

    public Course updateCourse(Course course){
        try(EntityManager em = emf.createEntityManager()){
            em.getTransaction().begin();
            em.merge(course);
            em.getTransaction().commit();
        }
        return course;
    }

    public boolean deleteCourse(int courseID){
        try(EntityManager em = emf.createEntityManager()){
            Course course = em.find(Course.class, courseID);
            em.getTransaction().begin();
            em.remove(course);
            em.getTransaction().commit();
            return true;
        }
    }
}
