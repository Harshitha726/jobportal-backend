package com.harshitha.jobportal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.harshitha.jobportal.entity.Application;
import com.harshitha.jobportal.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repo;

    public Application applyJob(Application app) {
        app.setStatus("APPLIED");
        return repo.save(app);
    }
}
