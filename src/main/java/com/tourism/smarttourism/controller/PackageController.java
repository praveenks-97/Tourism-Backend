package com.tourism.smarttourism.controller;

import com.tourism.smarttourism.entity.TourPackage;
import com.tourism.smarttourism.service.PackageService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/packages")
@CrossOrigin(origins = "http://localhost:3000")
public class PackageController {

    private final PackageService service;

    public PackageController(PackageService service) {
        this.service = service;
    }

    @GetMapping
    public List<TourPackage> getAllPackages() {
        return service.getAllPackages();
    }

    @GetMapping("/{id}")
    public TourPackage getPackageById(@PathVariable Long id) {
        return service.getPackageById(id);
    }

    @PostMapping
    public TourPackage addPackage(@RequestBody TourPackage tourPackage) {
        return service.addPackage(tourPackage);
    }
}