
package com.example.demo.service;

import com.example.demo.entity.*;
import com.example.demo.repository.*;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LookupService {

    private final PositionRepository positionRepository;
    private final DepartmentRepository departmentRepository;
    private final ApplicationRepository applicationRepository;
    private final EnvironmentRepository environmentRepository;
    private final DurationTypeRepository durationTypeRepository;
    private final UserTypeRepository userTypeRepository;
    private final ActiveStatusRepository activeStatusRepository;

    public LookupService(
            PositionRepository positionRepository,
            DepartmentRepository departmentRepository,
            ApplicationRepository applicationRepository,
            EnvironmentRepository environmentRepository,
            DurationTypeRepository durationTypeRepository,
            UserTypeRepository userTypeRepository,
            ActiveStatusRepository activeStatusRepository) {

        this.positionRepository = positionRepository;
        this.departmentRepository = departmentRepository;
        this.applicationRepository = applicationRepository;
        this.environmentRepository = environmentRepository;
        this.durationTypeRepository = durationTypeRepository;
        this.userTypeRepository = userTypeRepository;
        this.activeStatusRepository = activeStatusRepository;
    }

    public List<Position> getPositions() {
        return positionRepository.findAll();
    }

    public List<Department> getDepartments() {
        return departmentRepository.findAll();
    }

    public List<Application> getApplications() {
        return applicationRepository.findAll();
    }

    public List<Environment> getEnvironments() {
        return environmentRepository.findAll();
    }

    public List<DurationType> getDurationTypes() {
        return durationTypeRepository.findAll();
    }

    public List<UserType> getUserTypes() {
        return userTypeRepository.findAll();
    }

    public List<ActiveStatus> getActiveStatuses() {
        return activeStatusRepository.findAll();
    }
}
