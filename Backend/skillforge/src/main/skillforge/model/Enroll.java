package com.example.skillforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eId;

    @ManyToOne
    private Users student;

    @ManyToOne
    private Course course;
}
