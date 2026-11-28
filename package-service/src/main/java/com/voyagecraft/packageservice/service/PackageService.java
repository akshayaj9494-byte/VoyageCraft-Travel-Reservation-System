package com.voyagecraft.packageservice.service;

import com.voyagecraft.packageservice.entity.TravelPackage;
import com.voyagecraft.packageservice.repository.TravelPackageRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PackageService {

    private final TravelPackageRepository repository;

    public PackageService(TravelPackageRepository repository) {
        this.repository = repository;
    }

    public List<TravelPackage> getAllPackages() {
        return repository.findAll();
    }

    public Optional<TravelPackage> getPackageById(Long id) {
        return repository.findById(id);
    }

    public TravelPackage createPackage(TravelPackage travelPackage) {
        return repository.save(travelPackage);
    }

    public TravelPackage updatePackage(
            Long id,
            TravelPackage updatedPackage) {

        TravelPackage existingPackage =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Package not found"));

        existingPackage.setDestination(
                updatedPackage.getDestination());

        existingPackage.setPrice(
                updatedPackage.getPrice());

        existingPackage.setAvailability(
                updatedPackage.getAvailability());

        return repository.save(existingPackage);
    }

    public void deletePackage(Long id) {
        repository.deleteById(id);
    }

    public boolean reduceAvailability(Long id) {

        TravelPackage travelPackage =
                repository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Package not found"));

        if (travelPackage.getAvailability() <= 0) {
            return false;
        }

        travelPackage.setAvailability(
                travelPackage.getAvailability() - 1);

        repository.save(travelPackage);

        return true;
    }
}