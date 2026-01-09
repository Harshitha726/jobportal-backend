package com.harshitha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harshitha.jobportal.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
}

