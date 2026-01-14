package com.harshitha.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.harshitha.jobportal.entity.Application;
import com.harshitha.jobportal.service.ApplicationService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/apply")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping
    public Application apply(@RequestBody Application app) {
        return service.applyJob(app);
    }
}
