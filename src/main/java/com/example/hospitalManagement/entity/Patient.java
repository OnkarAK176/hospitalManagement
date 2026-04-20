package com.example.hospitalManagement.entity;

import com.example.hospitalManagement.BloodType.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString  //This helps to reduce the code for converting to string,this applies tostring to all fields
@Table(name = "patient",
        uniqueConstraints = {
//        @UniqueConstraint(name="unique_col_name",columnNames = {"email"}),      This line can be commented because we have used @Column(unique = true) ata email field below
                @UniqueConstraint(name="unique_patient_name_bd",columnNames = {"name","birthDate"})
        },
        indexes = {
        @Index(name="patient_birth_date",columnList = "birthDate")
        }
)
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;

    @ToString.Exclude//This is used to exclude the particular field
    private LocalDate birthDate;
    private String gender;

    @Column(unique = true,nullable = false,updatable = true)
    private String email;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

//    @Override            This is the code used to convert object to String
    //instead of writing this much we can use a @ToString method which is used above
//    public String toString() {
//        return "Patient{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", birthDate=" + birthDate +
//                ", gender='" + gender + '\'' +
//                ", email='" + email + '\'' +
//                '}';
//    }
}
