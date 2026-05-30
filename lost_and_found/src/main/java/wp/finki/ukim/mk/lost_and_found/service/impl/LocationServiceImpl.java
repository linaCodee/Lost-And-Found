package wp.finki.ukim.mk.lost_and_found.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import wp.finki.ukim.mk.lost_and_found.model.Location;
import wp.finki.ukim.mk.lost_and_found.model.exceptions.LocationNotFoundException;
import wp.finki.ukim.mk.lost_and_found.repository.LocationRepository;
import wp.finki.ukim.mk.lost_and_found.service.LocationService;

import java.util.List;

@Service
@AllArgsConstructor
public class LocationServiceImpl implements LocationService {
    private final LocationRepository locationRepository;


    @Override
    public Location findById(Long id) {
        return locationRepository.findById(id).orElseThrow(LocationNotFoundException::new);
    }

    @Override
    public Location create(String municipality) {
        if (municipality==null){
            throw new IllegalArgumentException();
        }
        Location location=new Location(municipality);
        return locationRepository.save(location);
    }

    @Override
    public List<Location> listAll() {
        return locationRepository.findAll();
    }
}
