package com.example.skillforge.Services;

import com.example.skillforge.Model.Enroll;
import com.example.skillforge.Repo.EnrollRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EnrollService {

    private final EnrollRepo repo;

    public Enroll enroll(Enroll enroll) {
        return repo.save(enroll);
    }
}
