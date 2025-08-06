package org.example.Service;

import org.example.Entity.Location;
import org.example.Repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LocationService {
    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public List<Location> getAllLocations() {
        return locationRepository.findAll();
    }

    public void saveLocation(Location location) {
        if (location.getLocationId() == null) {
            location.setCreatedAt(LocalDateTime.now());
        }
        location.setUpdatedAt(LocalDateTime.now());
        locationRepository.save(location);
    }
}
