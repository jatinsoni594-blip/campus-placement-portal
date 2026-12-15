

package com.example.campus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlacementApplicationRepository
        extends JpaRepository<PlacementApplication, Long> {

    // Find all applications of a student
    List<PlacementApplication> findByStudent_Id(Long studentId);

    // Find all applications for a placement
    List<PlacementApplication> findByPlacement_Id(Long placementId);

    // Check whether student already applied for this placement
    boolean existsByStudent_IdAndPlacement_Id(
            Long studentId,
            Long placementId
    );

    // Find applications by status
    List<PlacementApplication> findByStatus(String status);
}
