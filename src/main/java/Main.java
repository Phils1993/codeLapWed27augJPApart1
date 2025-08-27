import app.config.HibernateConfig;
import app.daos.CourseDAO;
import app.daos.StudentDAO;
import app.entities.Course;
import app.entities.Student;
import app.enums.StudentStatus;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();

        // nr. 1 Create new student
        StudentDAO studentDAO = new StudentDAO(emf);
        List<Student> students = Student.getStudents();
        students.forEach(studentDAO::createStudents);

        // nr. 2 Create new course
        CourseDAO courseDAO = new CourseDAO(emf);
        List<Course> courses= Course.fillDBWithCourses();
        courses.forEach(courseDAO::createCourse);



        // nr. 3 Update student information
        // 1️⃣ Get the student from your list
        Student studentToUpdate = students.get(0);

        // 2️⃣ Modify the field
        studentToUpdate.setStatus(StudentStatus.SUSPENDED);

        // 3️⃣ Persist changes
        Student updatedStudent = studentDAO.updateStudent(studentToUpdate);

        System.out.println("Updated student with id " + updatedStudent.getId());

        // nr. 4 Update course information
        Course courseToUpdate = courses.get(0);
        courseToUpdate.setTeacher("Mr. Miyaki");
        Course updatedCourse = courseDAO.updateCourse(courseToUpdate);
        System.out.println("Updated course: " + updatedCourse);

        // nr. 5 Delete student
        studentDAO.deleteStudent(1);
        System.out.println("Deleted student with id " + studentToUpdate.getId());

        // nr 6. Delete course
        Course courseToDelete = courses.get(0);
        boolean deleteCourse = courseDAO.deleteCourse(courseToDelete.getId());
        System.out.println("Deleted course: " + deleteCourse);

        // nr. 7 List all students
        List<Student> foundAllStudents = studentDAO.findAllStudents();
        System.out.println("All students " + foundAllStudents);

        // nr. 8 List all courses
        List<Course> foundAllCourses = courseDAO.findAllCourses();
        System.out.println("All courses " + foundAllCourses);





        emf.close();
    }
}
