package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class GPUserService {

private final GPUserRepository gpUserRepository;
private final GPAmendmentService amendmentService;

private final PositionRepository positionRepository;
private final DepartmentRepository departmentRepository;
private final ApplicationRepository applicationRepository;
private final EnvironmentRepository environmentRepository;
private final DurationTypeRepository durationTypeRepository;
private final UserTypeRepository userTypeRepository;
private final ActiveStatusRepository activeStatusRepository;

public GPUserService(
        GPUserRepository gpUserRepository,
        GPAmendmentService amendmentService,
        PositionRepository positionRepository,
        DepartmentRepository departmentRepository,
        ApplicationRepository applicationRepository,
        EnvironmentRepository environmentRepository,
        DurationTypeRepository durationTypeRepository,
        UserTypeRepository userTypeRepository,
        ActiveStatusRepository activeStatusRepository) {

    this.gpUserRepository = gpUserRepository;
    this.amendmentService = amendmentService;
    this.positionRepository = positionRepository;
    this.departmentRepository = departmentRepository;
    this.applicationRepository = applicationRepository;
    this.environmentRepository = environmentRepository;
    this.durationTypeRepository = durationTypeRepository;
    this.userTypeRepository = userTypeRepository;
    this.activeStatusRepository = activeStatusRepository;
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

    // Resolve lookup entities from the database
    Position position = positionRepository.findById(
            requireId(updatedUser.getPosition(), "Position"))
            .orElseThrow(() ->
                    new RuntimeException("Position not found"));

    Department department = departmentRepository.findById(
            requireId(updatedUser.getDepartment(), "Department"))
            .orElseThrow(() ->
                    new RuntimeException("Department not found"));

    Application application = applicationRepository.findById(
            requireId(updatedUser.getApplication(), "Application"))
            .orElseThrow(() ->
                    new RuntimeException("Application not found"));

    Environment environment = environmentRepository.findById(
            requireId(updatedUser.getEnvironment(), "Environment"))
            .orElseThrow(() ->
                    new RuntimeException("Environment not found"));

    DurationType durationType = durationTypeRepository.findById(
            requireId(updatedUser.getDurationType(), "Duration Type"))
            .orElseThrow(() ->
                    new RuntimeException("Duration Type not found"));

    UserType userType = userTypeRepository.findById(
            requireId(updatedUser.getUserType(), "User Type"))
            .orElseThrow(() ->
                    new RuntimeException("User Type not found"));

    ActiveStatus activeStatus = activeStatusRepository.findById(
            requireId(updatedUser.getActiveStatus(), "Active Status"))
            .orElseThrow(() ->
                    new RuntimeException("Active Status not found"));

    StringBuilder changeNote = new StringBuilder();addChange(changeNote, "Name",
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
            existingUser.getPosition().getId(), position.getId());

    addChange(changeNote, "Department",
            existingUser.getDepartment().getId(), department.getId());

    addChange(changeNote, "Application",
            existingUser.getApplication().getId(), application.getId());

    addChange(changeNote, "Environment",
            existingUser.getEnvironment().getId(), environment.getId());

    addChange(changeNote, "Duration Type",
            existingUser.getDurationType().getId(), durationType.getId());

    addChange(changeNote, "User Type",
            existingUser.getUserType().getId(), userType.getId());

    addChange(changeNote, "Active Status",
            existingUser.getActiveStatus().getId(), activeStatus.getId());

    // Update user fields
    existingUser.setName(updatedUser.getName());
    existingUser.setClientIp(updatedUser.getClientIp());
    existingUser.setPosition(position);
    existingUser.setDepartment(department);
    existingUser.setApplication(application);
    existingUser.setEnvironment(environment);
    existingUser.setDurationType(durationType);
    existingUser.setUserType(userType);
    existingUser.setEmail(updatedUser.getEmail());
    existingUser.setActiveStatus(activeStatus);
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

private Long requireId(Object entity, String fieldName) {

    if (entity == null) {
        throw new IllegalArgumentException(
                fieldName + " is required");
    }

    Long entityId = null;

    if (entity instanceof Position) {
        entityId = ((Position) entity).getId();
    } else if (entity instanceof Department) {
        entityId = ((Department) entity).getId();
    } else if (entity instanceof Application) {
        entityId = ((Application) entity).getId();
    } else if (entity instanceof Environment) {
        entityId = ((Environment) entity).getId();
    } else if (entity instanceof DurationType) {
        entityId = ((DurationType) entity).getId();
    } else if (entity instanceof UserType) {
        entityId = ((UserType) entity).getId();
    } else if (entity instanceof ActiveStatus) {
        entityId = ((ActiveStatus) entity).getId();
    }

    if (entityId == null) {
        throw new IllegalArgumentException(
                fieldName + " ID is required");
    }

    return entityId;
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