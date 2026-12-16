package com.example.demo.service;

import com.example.demo.entity.GPAmendment;
import com.example.demo.entity.GPUser;
import com.example.demo.repository.GPAmendmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GPAmendmentService {

    private final GPAmendmentRepository amendmentRepository;

    public GPAmendmentService(GPAmendmentRepository amendmentRepository) {
        this.amendmentRepository = amendmentRepository;
    }

    public GPAmendment recordView(GPUser user) {
        GPAmendment amendment = new GPAmendment();
        amendment.setGpUser(user);
        amendment.setStaffId(user.getStaffId());
        amendment.setChangedAt(LocalDateTime.now());
        amendment.setChangeNote("Viewed user record");

        return amendmentRepository.save(amendment);
    }

    public GPAmendment recordUpdate(GPUser user, String changeNote) {
        GPAmendment amendment = new GPAmendment();
        amendment.setGpUser(user);
        amendment.setStaffId(user.getStaffId());
        amendment.setChangedAt(LocalDateTime.now());
        amendment.setChangeNote(changeNote);

        return amendmentRepository.save(amendment);
    }

    public List<GPAmendment> getAmendmentsByStaffId(String staffId) {
        return amendmentRepository
                .findByStaffIdOrderByChangedAtDesc(staffId);
    }
}