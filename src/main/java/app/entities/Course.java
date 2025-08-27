package app.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int course_id;
    private String name;
    private String teacher;
    private String semester;
    private String classRoom;

    public Course(String name, String teacher, String semester, String classRoom) {
        this.name = name;
        this.teacher = teacher;
        this.semester = semester;
        this.classRoom = classRoom;
    }

    // Example: a derived field (computed, not stored in DB)
    @Transient
    public String timeOfCourse() {
        // for now, return something meaningful later
        return semester + " - " + classRoom;
    }


    public static List<Course> fillDBWithCourses() {
        return List.of(
                Course.builder()
                        .name("Mathematics 101")
                        .teacher("Dr. Hansen")
                        .semester("Fall 2025")
                        .classRoom("Room A2")
                        .build(),

                Course.builder()
                        .name("Physics 201")
                        .teacher("Dr. Jensen")
                        .semester("Fall 2025")
                        .classRoom("Room B1")
                        .build(),

                Course.builder()
                        .name("Computer Science 301")
                        .teacher("Prof. Nielsen")
                        .semester("Spring 2026")
                        .classRoom("Room C3")
                        .build(),

                Course.builder()
                        .name("History of Denmark")
                        .teacher("Dr. Sørensen")
                        .semester("Fall 2025")
                        .classRoom("Room D4")
                        .build(),

                Course.builder()
                        .name("Economics 101")
                        .teacher("Prof. Andersen")
                        .semester("Spring 2026")
                        .classRoom("Room E5")
                        .build()
        );
    }


    public int getId() {
        return course_id;
    }
}


