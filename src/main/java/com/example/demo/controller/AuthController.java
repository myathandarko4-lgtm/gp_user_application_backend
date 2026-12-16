
package com.example.demo.controller;

import com.example.demo.entity.AppUser;
import com.example.demo.service.AuthService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(
        origins = "http://localhost:4200",
        allowCredentials = "true"
)
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody Map<String, String> request,
            HttpSession session) {

        String username = request.get("username");
        String password = request.get("password");

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(message(false, "Username and password are required"));
        }

        boolean success = authService.login(username, password);

        if (success) {
            session.setAttribute("username", username);
            return ResponseEntity.ok(message(true, "Login successful"));
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(message(false, "Invalid username or password"));
    }

    // LOGOUT
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {

        session.invalidate();

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logout successful");

        return ResponseEntity.ok(response);
    }

    // CHECK LOGIN
    @GetMapping("/me")
    public ResponseEntity<?> checkLogin(HttpSession session) {

        String username = (String) session.getAttribute("username");

        Map<String, Object> response = new HashMap<>();

        response.put("loggedIn", username != null);
        response.put("username", username);

        return ResponseEntity.ok(response);
    }

    // CREATE USER
    @PostMapping("/users")
    public ResponseEntity<?> createUser(
            @RequestBody AppUser user) {

        try {
            AppUser savedUser = authService.createUser(user);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(savedUser);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(message(false, e.getMessage()));
        }
    }

    // READ ALL USERS
    @GetMapping("/users")
    public ResponseEntity<List<AppUser>> getAllUsers() {

        return ResponseEntity.ok(authService.getAllUsers());
    }

    // READ USER BY ID
    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Integer id) {

        return authService.getUserById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE USER
    @PutMapping("/users/{id}")
    public ResponseEntity<?> updateUser(
            @PathVariable Integer id,
            @RequestBody AppUser user) {

        try {
            return authService.updateUser(id, user)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(message(false, e.getMessage()));
        }
    }

    // DELETE USER
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {

        boolean deleted = authService.deleteUser(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                message(true, "User deleted successfully")
        );
    }

    private Map<String, Object> message(
            boolean success, String text) {

        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("message", text);

        return response;
    }
}
