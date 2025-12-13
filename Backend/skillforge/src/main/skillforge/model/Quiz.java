package com.example.skillforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long qId;

    private String title;
    private boolean generatedByAi;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}
