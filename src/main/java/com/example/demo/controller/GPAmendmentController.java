package com.example.demo.controller;

import com.example.demo.entity.GPAmendment;
import com.example.demo.entity.GPUser;
import com.example.demo.service.GPAmendmentService;
import com.example.demo.service.GPUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gp-users")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4301"})
public class GPAmendmentController {

    private final GPAmendmentService amendmentService;
    private final GPUserService gpUserService;

    public GPAmendmentController(
            GPAmendmentService amendmentService,
            GPUserService gpUserService) {
        this.amendmentService = amendmentService;
        this.gpUserService = gpUserService;
    }

    // Record a view and return amendment history
    @GetMapping("/{staffId}/amendments")
    public ResponseEntity<List<GPAmendment>> getAmendments(
            @PathVariable String staffId) {

        GPUser user = gpUserService.getUserByStaffId(staffId)
                .orElse(null);

        if (user == null) {
            return ResponseEntity.notFound().build();
        }

        amendmentService.recordView(user);

        return ResponseEntity.ok(
                amendmentService.getAmendmentsByStaffId(staffId));
    }
}