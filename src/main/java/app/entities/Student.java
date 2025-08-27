package app.entities;


import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import app.enums.StudentStatus;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder


public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String phone;
    private String email;
    private String address;

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    private LocalDate birthdate;
    private LocalDate dateOfEnrollment;



   // @ElementCollection
    //private Set<Integer> courseIds;

    public Student(String name, String phone, String email, String address, StudentStatus status) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public static List<Student> getStudents() {
        return List.of(
                Student.builder()
                        .name("Alice Johnson")
                        .email("alice@example.com")
                        .phone("123456789")
                        .address("Amalienborg Slotsplads 5, 1257 København K")
                        .status(StudentStatus.ACTIVE)
                        .birthdate(LocalDate.of(2000, 5, 12))
                        .dateOfEnrollment(LocalDate.now())

                        .build(),

                Student.builder()
                        .name("Bob Smith")
                        .email("bob@example.com")
                        .phone("123456789")
                        .address("Christiansborg Slotsplads 1, 1218 København K")
                        .status(StudentStatus.INACTIVE)
                        .birthdate(LocalDate.of(1998, 3, 8))
                        .dateOfEnrollment(LocalDate.of(2016, 9, 1))
                        .build(),

                Student.builder()
                        .name("Clara White")
                        .email("clara@example.com")
                        .phone("123456789")
                        .address("Rådhuspladsen 1, 1550 København V")
                        .status(StudentStatus.GRADUATED)
                        .birthdate(LocalDate.of(1995, 7, 20)) // added for consistency
                        .dateOfEnrollment(LocalDate.of(2014, 9, 1))
                        .build()
        );
    }

}

