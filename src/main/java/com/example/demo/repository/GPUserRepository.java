package com.example.demo.repository;

import com.example.demo.entity.GPUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GPUserRepository extends JpaRepository<GPUser, Long> {

    Optional<GPUser> findByStaffId(String staffId);

    boolean existsByStaffId(String staffId);
}