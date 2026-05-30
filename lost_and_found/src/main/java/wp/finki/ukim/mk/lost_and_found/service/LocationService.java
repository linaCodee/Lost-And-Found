package wp.finki.ukim.mk.lost_and_found.service;

import wp.finki.ukim.mk.lost_and_found.model.Location;

import java.util.List;

public interface LocationService {
    Location findById(Long id);
    Location create(String municipality);
    List<Location> listAll();

}
