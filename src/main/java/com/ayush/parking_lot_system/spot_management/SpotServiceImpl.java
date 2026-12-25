package com.ayush.parking_lot_system.spot_management;

import com.ayush.parking_lot_system.parking.Vehicle;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SpotServiceImpl implements SpotService{
    private final SpotRepository spotRepository;

    public SpotServiceImpl(SpotRepository spotRepository) {
        this.spotRepository = spotRepository;
    }

    @Override
    public Optional<Spot> searchEmptySpot() {
        return spotRepository.findEmptySpot();
    }

    @Override
    public Spot fillSpot(Vehicle vehicle, Spot spot) {
        spot.setVehicle(vehicle);
        return spotRepository.save(spot);
    }
}
