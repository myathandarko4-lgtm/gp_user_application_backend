package com.example.demo.repository;

import com.example.demo.entity.GPAmendment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GPAmendmentRepository extends JpaRepository<GPAmendment, Long> {

    List<GPAmendment> findByStaffIdOrderByChangedAtDesc(String staffId);
}