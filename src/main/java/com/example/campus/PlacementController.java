
package com.example.campus;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/placements")
public class PlacementController {

    private final PlacementRepository placementRepository;

    public PlacementController(
            PlacementRepository placementRepository) {
        this.placementRepository = placementRepository;
    }

    // Add a placement
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Placement addPlacement(
            @Valid @RequestBody Placement placement) {
        return placementRepository.save(placement);
    }

    // Get all placements
    @GetMapping
    public List<Placement> getAllPlacements() {
        return placementRepository.findAll();
    }

    // Get one placement by ID
    @GetMapping("/{id}")
    public Placement getPlacementById(@PathVariable Long id) {
        return placementRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Placement not found"));
    }

    // Update a placement
    @PutMapping("/{id}")
    public Placement updatePlacement(
            @PathVariable Long id,
            @Valid @RequestBody Placement updatedPlacement) {

        Placement placement = placementRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Placement not found"));

        placement.setCompanyName(updatedPlacement.getCompanyName());
        placement.setJobRole(updatedPlacement.getJobRole());
        placement.setPackageLpa(updatedPlacement.getPackageLpa());
        placement.setEligibilityCriteria(
                updatedPlacement.getEligibilityCriteria());
        placement.setDeadline(updatedPlacement.getDeadline());
        placement.setDescription(updatedPlacement.getDescription());

        return placementRepository.save(placement);
    }

    // Delete a placement
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletePlacement(@PathVariable Long id) {
        if (!placementRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Placement not found");
        }

        placementRepository.deleteById(id);
    }
}





