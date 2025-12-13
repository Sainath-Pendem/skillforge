package com.example.skillforge.repo;

public interface EnrollRepo extends JpaRepository<Enroll, Long> {
    List<Enroll> findByStudent_Id(Long studentId);
}
