
package com.example.campus;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final StudentRepository studentRepository;
    private final PlacementRepository placementRepository;
    private final PlacementApplicationRepository applicationRepository;

    public AdminController(
            StudentRepository studentRepository,
            PlacementRepository placementRepository,
            PlacementApplicationRepository applicationRepository) {

        this.studentRepository = studentRepository;
        this.placementRepository = placementRepository;
        this.applicationRepository = applicationRepository;
    }

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboardSummary() {

        long totalStudents = studentRepository.count();

        long totalPlacements = placementRepository.count();

        long totalApplications = applicationRepository.count();

        // Active placements
        long activePlacements = placementRepository.findAll()
                .stream()
                .filter(p -> p.getDeadline() != null)
                .filter(p -> !p.getDeadline().isBefore(LocalDate.now()))
                .count();

        // Fetch all applications
        List<PlacementApplication> applications =
                applicationRepository.findAll();

        // Selected applications
        long selectedApplications = applications.stream()
                .filter(a -> a.getStatus() != null)
                .filter(a -> a.getStatus().toString()
                        .equalsIgnoreCase("SELECTED"))
                .count();

        // Rejected applications
        long rejectedApplications = applications.stream()
                .filter(a -> a.getStatus() != null)
                .filter(a -> a.getStatus().toString()
                        .equalsIgnoreCase("REJECTED"))
                .count();

        // Placement success rate
        double successRate = totalApplications == 0
                ? 0.0
                : (selectedApplications * 100.0) / totalApplications;

        return Map.of(
                "totalStudents", totalStudents,
                "totalPlacements", totalPlacements,
                "activePlacements", activePlacements,
                "totalApplications", totalApplications,
                "selectedApplications", selectedApplications,
                "rejectedApplications", rejectedApplications,
                "placementSuccessRate",
                Math.round(successRate * 100.0) / 100.0
        );
    }
}
