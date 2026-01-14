package com.harshitha.jobportal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harshitha.jobportal.entity.Job;
import com.harshitha.jobportal.service.JobService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/jobs")
public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return service.addJob(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return service.getAllJobs();
    }
}
