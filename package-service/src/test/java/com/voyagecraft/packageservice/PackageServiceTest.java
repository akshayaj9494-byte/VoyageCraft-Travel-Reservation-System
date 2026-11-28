package com.voyagecraft.packageservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.voyagecraft.packageservice.entity.TravelPackage;
import com.voyagecraft.packageservice.repository.TravelPackageRepository;
import com.voyagecraft.packageservice.service.PackageService;

@ExtendWith(MockitoExtension.class)
class PackageServiceTest {

    @Mock
    private TravelPackageRepository packageRepository;

    @InjectMocks
    private PackageService packageService;

    @Test
    void shouldFindPackageById() {

        TravelPackage travelPackage =
                new TravelPackage("Goa", 15000.0, 10);

        when(packageRepository.findById(1L))
                .thenReturn(Optional.of(travelPackage));

        Optional<TravelPackage> result =
                packageService.getPackageById(1L);

        assertNotNull(result);
        assertEquals(true, result.isPresent());
        assertEquals("Goa", result.get().getDestination());
        assertEquals(15000.0, result.get().getPrice());
        assertEquals(10, result.get().getAvailability());
    }

    @Test
    void shouldCreatePackage() {

        TravelPackage travelPackage =
                new TravelPackage("Hyderabad", 12000.0, 20);

        when(packageRepository.save(any(TravelPackage.class)))
                .thenReturn(travelPackage);

        TravelPackage result =
                packageService.createPackage(travelPackage);

        assertNotNull(result);
        assertEquals("Hyderabad", result.getDestination());
        assertEquals(12000.0, result.getPrice());
        assertEquals(20, result.getAvailability());
    }
}