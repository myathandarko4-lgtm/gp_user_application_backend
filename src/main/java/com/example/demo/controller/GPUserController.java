package com.example.demo.controller;

import com.example.demo.entity.GPUser;
import com.example.demo.service.GPUserService;
import com.example.demo.service.GPUserExcelService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/gp-users")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4301"})
public class GPUserController {

    private final GPUserService gpUserService;
    private final GPUserExcelService excelService;

    public GPUserController(
            GPUserService gpUserService,
            GPUserExcelService excelService) {

        this.gpUserService = gpUserService;
        this.excelService = excelService;
    }

    // List all GP users
    @GetMapping
    public ResponseEntity<List<GPUser>> getAllUsers() {
        return ResponseEntity.ok(gpUserService.getAllUsers());
    }

    // Download GP Users Excel
    @GetMapping("/export")
    public ResponseEntity<byte[]> exportUsersToExcel()
            throws IOException {

        byte[] excelFile = excelService.exportUsersToExcel();

        return ResponseEntity.ok()
                .header(
                    HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=gp-users.xlsx"
                )
                .contentType(MediaType.parseMediaType(
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                ))
                .body(excelFile);
    }

    // Get GP user by ID (for Edit Form)
    @GetMapping("/id/{id}")
    public ResponseEntity<GPUser> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                gpUserService.getUserById(id));
    }

    // Search GP user by Staff ID
    @GetMapping("/{staffId}")
    public ResponseEntity<GPUser> getUserByStaffId(
            @PathVariable String staffId) {

        return gpUserService.getUserByStaffId(staffId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update GP user
    @PutMapping("/{id}")
    public ResponseEntity<GPUser> updateUser(
            @PathVariable Long id,
            @RequestBody GPUser updatedUser) {

        return ResponseEntity.ok(
                gpUserService.updateUser(id, updatedUser));
    }
}