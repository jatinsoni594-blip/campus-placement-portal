package com.example.campus;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class PlacementApplicationService {

    private static final Set<String> ALLOWED_STATUSES =
            Set.of("APPLIED", "SHORTLISTED", "SELECTED", "REJECTED");

    private final PlacementApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final PlacementRepository placementRepository;

    public PlacementApplicationService(
            PlacementApplicationRepository applicationRepository,
            StudentRepository studentRepository,
            PlacementRepository placementRepository) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.placementRepository = placementRepository;
    }

    @Transactional
    public PlacementApplication applyForPlacement(Long studentId, Long placementId) {
        if (studentId == null || placementId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Student and placement are required");
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Student not found"));

        Placement placement = placementRepository.findById(placementId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Placement not found"));

        if (placement.getDeadline() == null
                || placement.getDeadline().isBefore(LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Application deadline has passed");
        }

        if (applicationRepository.existsByStudent_IdAndPlacement_Id(
                studentId, placementId)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "You have already applied for this placement");
        }

        PlacementApplication application = new PlacementApplication();
        application.setStudent(student);
        application.setPlacement(placement);
        application.setStatus("APPLIED");
        return applicationRepository.save(application);
    }

    public List<PlacementApplication> getAllApplications() {
        return applicationRepository.findAll();
    }

    public List<PlacementApplication> getApplicationsByStudent(Long studentId) {
        return applicationRepository.findByStudent_Id(studentId);
    }

    public List<PlacementApplication> getApplicationsByPlacement(Long placementId) {
        return applicationRepository.findByPlacement_Id(placementId);
    }

    public List<PlacementApplication> getApplicationsByStatus(String status) {
        return applicationRepository.findByStatus(status);
    }

    @Transactional
    public PlacementApplication updateApplicationStatus(Long applicationId, String status) {
        if (status == null || status.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Application status is required");
        }
        String normalizedStatus = status.trim().toUpperCase(Locale.ROOT);
        if (!ALLOWED_STATUSES.contains(normalizedStatus)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Invalid status. Allowed values: " + ALLOWED_STATUSES);
        }

        PlacementApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Application not found"));
        application.setStatus(normalizedStatus);
        return applicationRepository.save(application);
    }
}
