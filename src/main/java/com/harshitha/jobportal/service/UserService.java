package com.harshitha.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harshitha.jobportal.entity.User;
import com.harshitha.jobportal.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User registerUser(User user) {
        return repo.save(user);
    }
}
