
package com.example.demo.service;

import com.example.demo.entity.AppUser;
import com.example.demo.repository.AppUserRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;

@Service
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    // LOGIN
    public boolean login(String username, String password) {

        AppUser user = appUserRepository
                .findByUsername(username)
                .orElse(null);

        return user != null &&
                passwordEncoder.matches(password, user.getPassword());
    }

    // CREATE
    public AppUser createUser(AppUser user) {

        if (user.getUsername() == null ||
                user.getUsername().trim().isEmpty()) {
            throw new IllegalArgumentException("Username is required");
        }

        if (user.getPassword() == null ||
                user.getPassword().isEmpty()) {
            throw new IllegalArgumentException("Password is required");
        }

        if (appUserRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        user.setId(null);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return appUserRepository.save(user);
    }

    // READ ALL
    public List<AppUser> getAllUsers() {
        return appUserRepository.findAll();
    }

    // READ BY ID
    public Optional<AppUser> getUserById(Integer id) {
        return appUserRepository.findById(id);
    }

    // UPDATE
    public Optional<AppUser> updateUser(Integer id, AppUser request) {

        return appUserRepository.findById(id).map(user -> {

            if (request.getUsername() != null &&
                    !request.getUsername().trim().isEmpty()) {

                Optional<AppUser> existing =
                        appUserRepository.findByUsername(request.getUsername());

                if (existing.isPresent() &&
                        !existing.get().getId().equals(id)) {
                    throw new IllegalArgumentException(
                            "Username already exists");
                }

                user.setUsername(request.getUsername());
            }

            if (request.getPassword() != null &&
                    !request.getPassword().isEmpty()) {

                user.setPassword(
                        passwordEncoder.encode(request.getPassword()));
            }

            return appUserRepository.save(user);
        });
    }

    // DELETE
    public boolean deleteUser(Integer id) {

        if (!appUserRepository.existsById(id)) {
            return false;
        }

        appUserRepository.deleteById(id);
        return true;
    }
}
