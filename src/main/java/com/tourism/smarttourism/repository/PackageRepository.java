package com.tourism.smarttourism.repository;

import com.tourism.smarttourism.entity.TourPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PackageRepository extends JpaRepository<TourPackage, Long> {
}