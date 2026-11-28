package com.voyagecraft.packageservice.repository;

import com.voyagecraft.packageservice.entity.TravelPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TravelPackageRepository extends JpaRepository<TravelPackage, Long> {
}