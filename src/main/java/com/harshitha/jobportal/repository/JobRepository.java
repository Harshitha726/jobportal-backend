package com.harshitha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.harshitha.jobportal.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {
}
