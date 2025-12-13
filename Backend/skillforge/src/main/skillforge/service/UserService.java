package com.example.skillforge.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.skillforge.repository.UsersRepo;
import com.example.skillforge.model.Users;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UsersRepo usersRepo;

    public Users saveUser(Users user) {
        return usersRepo.save(user);
    }

    public List<Users> getAllUsers() {
        return usersRepo.findAll();
    }
}
