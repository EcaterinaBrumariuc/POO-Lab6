package com.example.University;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "students")
public class Student extends Person {
    private String enrollmentNumber;
    private int year;
}
