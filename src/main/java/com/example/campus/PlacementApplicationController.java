package com.example.campus;

import java.util.List;
import java.util.Locale;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/applications")
public class PlacementApplicationController {

    private final PlacementApplicationService applicationService;
    private final AppUserRepository appUserRepository;

    public PlacementApplicationController(
            PlacementApplicationService applicationService,
            AppUserRepository appUserRepository) {
        this.applicationService = applicationService;
        this.appUserRepository = appUserRepository;
    }

    // Student applies using the identity of the logged-in account.
    @PostMapping
    public ResponseEntity<PlacementApplication> applyForPlacement(
            @RequestParam Long placementId,
            Authentication authentication) {

        AppUser user = getLoggedInStudent(authentication);
        PlacementApplication application = applicationService.applyForPlacement(
                user.getStudentId(), placementId);
        return ResponseEntity.status(HttpStatus.CREATED).body(application);
    }

    // Legacy endpoint retained for existing clients; still requires a student login.
    @PostMapping("/apply")
    public ResponseEntity<PlacementApplication> applyForPlacementLegacy(
            @RequestBody ApplyRequest request,
            Authentication authentication) {
        AppUser user = getLoggedInStudent(authentication);
        if (request.getStudentId() != null
                && !request.getStudentId().equals(user.getStudentId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only apply using your own student account");
        }
        PlacementApplication application = applicationService.applyForPlacement(
                user.getStudentId(), request.getPlacementId());
        return ResponseEntity.status(HttpStatus.CREATED).body(application);
    }

    @GetMapping
    public ResponseEntity<List<PlacementApplication>> getAllApplications() {
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @GetMapping("/my")
    public ResponseEntity<List<PlacementApplication>> getMyApplications(
            Authentication authentication) {
        AppUser user = getLoggedInStudent(authentication);
        return ResponseEntity.ok(
                applicationService.getApplicationsByStudent(user.getStudentId()));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<PlacementApplication>> getApplicationsByStudent(
            @PathVariable Long studentId, Authentication authentication) {
        AppUser user = getLoggedInStudent(authentication);
        if (!studentId.equals(user.getStudentId())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "You can only view your own applications");
        }
        return ResponseEntity.ok(applicationService.getApplicationsByStudent(studentId));
    }

    @GetMapping("/placement/{placementId}")
    public ResponseEntity<List<PlacementApplication>> getApplicationsByPlacement(
            @PathVariable Long placementId) {
        return ResponseEntity.ok(
                applicationService.getApplicationsByPlacement(placementId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<PlacementApplication>> getApplicationsByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(applicationService.getApplicationsByStatus(
                status.toUpperCase(Locale.ROOT)));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<PlacementApplication> updateApplicationStatus(
            @PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(applicationService.updateApplicationStatus(id, status));
    }

    private AppUser getLoggedInStudent(Authentication authentication) {
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "Please log in");
        }
        AppUser user = appUserRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED, "Account not found"));
        if (!"STUDENT".equalsIgnoreCase(user.getRole())
                || user.getStudentId() == null) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN,
                    "A linked student account is required");
        }
        return user;
    }

    public static class ApplyRequest {
        private Long studentId;
        private Long placementId;
        public Long getStudentId() { return studentId; }
        public void setStudentId(Long studentId) { this.studentId = studentId; }
        public Long getPlacementId() { return placementId; }
        public void setPlacementId(Long placementId) { this.placementId = placementId; }
    }
}
