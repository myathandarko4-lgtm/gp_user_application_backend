package com.example.demo.controller;

import com.example.demo.entity.ActiveStatus;
import com.example.demo.repository.ActiveStatusRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/active-statuses")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4301"})
public class ActiveStatusController {

    private final ActiveStatusRepository activeStatusRepository;

    public ActiveStatusController(
            ActiveStatusRepository activeStatusRepository) {
        this.activeStatusRepository = activeStatusRepository;
    }

    @GetMapping
    public List<ActiveStatus> getAllActiveStatuses() {
        return activeStatusRepository.findAll();
    }
}