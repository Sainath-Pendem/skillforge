package com.example.skillforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cId;

    private String title;
    private String description;

    private String difficultyLevel;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Users instructor;
}
