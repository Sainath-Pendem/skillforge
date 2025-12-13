package com.example.skillforge.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.skillforge.repository.CourseRepo;
import com.example.skillforge.model.Course;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepo courseRepo;

    public Course saveCourse(Course course) {
        return courseRepo.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }
}
