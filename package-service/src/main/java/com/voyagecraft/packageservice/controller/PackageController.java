package com.voyagecraft.packageservice.controller;

import com.voyagecraft.packageservice.entity.TravelPackage;
import com.voyagecraft.packageservice.service.PackageService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/packages")
public class PackageController {

    private final PackageService packageService;

    @Value("${server.port}")
    private String serverPort;

    public PackageController(PackageService packageService) {
        this.packageService = packageService;
    }

    @GetMapping
    public ResponseEntity<List<TravelPackage>> getAllPackages() {
        System.out.println("Request handled by Package Service on port: " + serverPort);
        return ResponseEntity.ok(packageService.getAllPackages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelPackage> getPackageById(
            @PathVariable Long id) {
        System.out.println("Request handled by port: " + serverPort);

        return packageService.getPackageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TravelPackage> createPackage(
            @RequestBody TravelPackage travelPackage) {
        System.out.println("Creating package on port: " + serverPort);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(packageService.createPackage(travelPackage));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TravelPackage> updatePackage(
            @PathVariable Long id,
            @RequestBody TravelPackage travelPackage) {
        System.out.println("Updating package on port: " + serverPort);

        return ResponseEntity.ok(
                packageService.updatePackage(id, travelPackage)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePackage(@PathVariable Long id) {
        System.out.println("Deleting package on port: " + serverPort);

        packageService.deletePackage(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/reduce-availability")
    public ResponseEntity<TravelPackage> reduceAvailability(
            @PathVariable Long id) {
        System.out.println("Reducing availability on port: " + serverPort);

        packageService.reduceAvailability(id);

        TravelPackage updatedPackage =
                packageService.getPackageById(id)
                        .orElseThrow(() ->
                                new RuntimeException("Package not found"));

        return ResponseEntity.ok(updatedPackage);
    }
}