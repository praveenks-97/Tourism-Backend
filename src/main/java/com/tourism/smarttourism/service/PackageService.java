package com.tourism.smarttourism.service;

import com.tourism.smarttourism.entity.TourPackage;
import com.tourism.smarttourism.repository.PackageRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PackageService {

    private final PackageRepository repository;

    public PackageService(PackageRepository repository) {
        this.repository = repository;
    }

    public List<TourPackage> getAllPackages() {
        return repository.findAll();
    }

    public TourPackage getPackageById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public TourPackage addPackage(TourPackage tourPackage) {
        return repository.save(tourPackage);
    }
}