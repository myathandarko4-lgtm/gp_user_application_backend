package com.example.demo.repository;

import com.example.demo.entity.DurationType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DurationTypeRepository extends JpaRepository<DurationType, Long> {
}