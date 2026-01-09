package com.harshitha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harshitha.jobportal.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Integer> {
}
