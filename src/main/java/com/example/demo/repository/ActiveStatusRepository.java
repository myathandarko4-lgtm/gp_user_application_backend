package com.example.demo.repository;

import com.example.demo.entity.ActiveStatus;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActiveStatusRepository extends JpaRepository<ActiveStatus, Long> {
}