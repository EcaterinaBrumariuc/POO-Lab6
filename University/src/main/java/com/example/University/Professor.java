package com.example.University;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "professors")
public class Professor extends Person {
    private String employeeId;
    private String title;
}
