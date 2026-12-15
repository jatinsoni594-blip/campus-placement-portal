
package com.example.campus;

import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/reports")
public class ReportController {

    private final StudentRepository studentRepository;
    private final PlacementRepository placementRepository;
    private final PlacementApplicationRepository applicationRepository;

    public ReportController(
            StudentRepository studentRepository,
            PlacementRepository placementRepository,
            PlacementApplicationRepository applicationRepository) {

        this.studentRepository = studentRepository;
        this.placementRepository = placementRepository;
        this.applicationRepository = applicationRepository;
    }

    private ResponseEntity<byte[]> createCsv(String filename, String csv) {

        byte[] content = ("\uFEFF" + csv).getBytes(StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + filename + "\"")
                .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                .body(content);
    }

    private String escapeCsv(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    // 1. Students Report
    @GetMapping("/students")
    public ResponseEntity<byte[]> downloadStudentsReport() {

        List<Student> students = studentRepository.findAll();

        StringBuilder csv = new StringBuilder();

        csv.append("ID,Name,Email,Course\n");

        for (Student student : students) {

            csv.append(student.getId()).append(",")
                    .append(escapeCsv(student.getName())).append(",")
                    .append(escapeCsv(student.getEmail())).append(",")
                    .append(escapeCsv(student.getCourse()))
                    .append("\n");
        }

        return createCsv("students.csv", csv.toString());
    }

    // 2. Placements Report
    @GetMapping("/placements")
    public ResponseEntity<byte[]> downloadPlacementsReport() {

        var placements = placementRepository.findAll();

        StringBuilder csv = new StringBuilder();

        csv.append("ID,Company,Job Role,Package LPA,Eligibility,Deadline\n");

        for (Placement placement : placements) {

            csv.append(placement.getId()).append(",")
                    .append(escapeCsv(placement.getCompanyName())).append(",")
                    .append(escapeCsv(placement.getJobRole())).append(",")
                    .append(placement.getPackageLpa()).append(",")
                    .append(escapeCsv(placement.getEligibilityCriteria())).append(",")
                    .append(escapeCsv(String.valueOf(placement.getDeadline())))
                    .append("\n");
        }

        return createCsv("placements.csv", csv.toString());
    }

    // 3. Applications Report
    @GetMapping("/applications")
    public ResponseEntity<byte[]> downloadApplicationsReport() {

        List<PlacementApplication> applications =
                applicationRepository.findAll();

        StringBuilder csv = new StringBuilder();

        csv.append("Application ID,Student Name,Student Email,Company,Job Role,Status,Applied At\n");

        for (PlacementApplication application : applications) {

            Student student = application.getStudent();
            Placement placement = application.getPlacement();

            csv.append(application.getId()).append(",")
                    .append(escapeCsv(student.getName())).append(",")
                    .append(escapeCsv(student.getEmail())).append(",")
                    .append(escapeCsv(placement.getCompanyName())).append(",")
                    .append(escapeCsv(placement.getJobRole())).append(",")
                    .append(escapeCsv(application.getStatus())).append(",")
                    .append(escapeCsv(String.valueOf(application.getAppliedAt())))
                    .append("\n");
        }

        return createCsv("applications.csv", csv.toString());
    }

    // 4. Application Status Report
    @GetMapping("/application-status")
    public ResponseEntity<byte[]> downloadApplicationStatusReport() {

        List<PlacementApplication> applications =
                applicationRepository.findAll();

        StringBuilder csv = new StringBuilder();

        csv.append("Status,Total Applications\n");

        String[] statuses = {
                "APPLIED", "SHORTLISTED", "SELECTED", "REJECTED"
        };

        for (String status : statuses) {

            long count = applications.stream()
                    .filter(a -> status.equalsIgnoreCase(a.getStatus()))
                    .count();

            csv.append(status).append(",")
                    .append(count).append("\n");
        }

        return createCsv("application-status.csv", csv.toString());
    }
}
