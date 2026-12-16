package com.example.demo.service;

import com.example.demo.entity.GPUser;
import com.example.demo.repository.GPUserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class GPUserService {

    private final GPUserRepository gpUserRepository;
    private final GPAmendmentService amendmentService;

    public GPUserService(
            GPUserRepository gpUserRepository,
            GPAmendmentService amendmentService) {
        this.gpUserRepository = gpUserRepository;
        this.amendmentService = amendmentService;
    }

    @Transactional(readOnly = true)
    public List<GPUser> getAllUsers() {
        return gpUserRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<GPUser> getUserByStaffId(String staffId) {
        return gpUserRepository.findByStaffId(staffId);
    }

    @Transactional(readOnly = true)
    public GPUser getUserById(Long id) {
        return gpUserRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("GP User not found"));
    }

    @Transactional
    public GPUser updateUser(Long id, GPUser updatedUser) {
        GPUser existingUser = getUserById(id);

        StringBuilder changeNote = new StringBuilder();

        addChange(changeNote, "Name",
                existingUser.getName(), updatedUser.getName());

        addChange(changeNote, "Client IP",
                existingUser.getClientIp(), updatedUser.getClientIp());

        addChange(changeNote, "Email",
                existingUser.getEmail(), updatedUser.getEmail());

        addChange(changeNote, "Start Date",
                existingUser.getStartDate(), updatedUser.getStartDate());

        addChange(changeNote, "End Date",
                existingUser.getEndDate(), updatedUser.getEndDate());

        addChange(changeNote, "Department Head Approval",
                existingUser.getDeptHeadApprove(),
                updatedUser.getDeptHeadApprove());

        addChange(changeNote, "IT Head Approval",
                existingUser.getItHeadApprove(),
                updatedUser.getItHeadApprove());

        addChange(changeNote, "Position",
                existingUser.getPosition().getId(),
                updatedUser.getPosition().getId());

        addChange(changeNote, "Department",
                existingUser.getDepartment().getId(),
                updatedUser.getDepartment().getId());

        addChange(changeNote, "Application",
                existingUser.getApplication().getId(),
                updatedUser.getApplication().getId());

        addChange(changeNote, "Environment",
                existingUser.getEnvironment().getId(),
                updatedUser.getEnvironment().getId());

        addChange(changeNote, "Duration Type",
                existingUser.getDurationType().getId(),
                updatedUser.getDurationType().getId());

        addChange(changeNote, "User Type",
                existingUser.getUserType().getId(),
                updatedUser.getUserType().getId());

        addChange(changeNote, "Active Status",
                existingUser.getActiveStatus().getId(),
                updatedUser.getActiveStatus().getId());

        existingUser.setName(updatedUser.getName());
        existingUser.setClientIp(updatedUser.getClientIp());
        existingUser.setPosition(updatedUser.getPosition());
        existingUser.setDepartment(updatedUser.getDepartment());
        existingUser.setApplication(updatedUser.getApplication());
        existingUser.setEnvironment(updatedUser.getEnvironment());
        existingUser.setDurationType(updatedUser.getDurationType());
        existingUser.setUserType(updatedUser.getUserType());
        existingUser.setEmail(updatedUser.getEmail());
        existingUser.setActiveStatus(updatedUser.getActiveStatus());
        existingUser.setStartDate(updatedUser.getStartDate());
        existingUser.setEndDate(updatedUser.getEndDate());
        existingUser.setDeptHeadApprove(updatedUser.getDeptHeadApprove());
        existingUser.setItHeadApprove(updatedUser.getItHeadApprove());
        existingUser.setUpdatedAt(LocalDateTime.now());

        GPUser savedUser = gpUserRepository.save(existingUser);

        if (changeNote.length() > 0) {
            amendmentService.recordUpdate(
                    savedUser, changeNote.toString());
        }

        return savedUser;
    }

    private void addChange(
            StringBuilder note,
            String field,
            Object oldValue,
            Object newValue) {

        if (oldValue == null ? newValue != null : !oldValue.equals(newValue)) {
            if (note.length() > 0) {
                note.append("; ");
            }

            note.append(field).append(" changed");
        }
    }
}