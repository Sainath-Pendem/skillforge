package com.example.skillforge.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sId;

    private String s_title;
    private String contentUrl;
    private String contentType;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}
