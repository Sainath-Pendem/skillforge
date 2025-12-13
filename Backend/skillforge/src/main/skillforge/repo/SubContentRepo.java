package com.example.skillforge.repo;

public interface SubContentRepo extends JpaRepository<SubContent, Long> {
    List<SubContent> findByCourse_cId(Long courseId);
}

