
package com.example.demo.controller;

import com.example.demo.service.LookupService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:4200")
public class LookupController {

    private final LookupService lookupService;

    public LookupController(LookupService lookupService) {
        this.lookupService = lookupService;
    }

    // 1. Position
    @GetMapping("/positions")
    public Object getPositions() {
        return lookupService.getPositions();
    }

    // 2. Department
    @GetMapping("/departments")
    public Object getDepartments() {
        return lookupService.getDepartments();
    }

    // 3. Application
    @GetMapping("/applications")
    public Object getApplications() {
        return lookupService.getApplications();
    }

    // 4. Environment
    @GetMapping("/environments")
    public Object getEnvironments() {
        return lookupService.getEnvironments();
    }

    // 5. Duration Type
    @GetMapping("/duration-types")
    public Object getDurationTypes() {
        return lookupService.getDurationTypes();
    }

    // 6. User Type
    @GetMapping("/user-types")
    public Object getUserTypes() {
        return lookupService.getUserTypes();
    }

    // 7. Active Status
    @GetMapping("/active-statuses")
    public Object getActiveStatuses() {
        return lookupService.getActiveStatuses();
    }
}
