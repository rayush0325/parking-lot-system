package com.ayush.parking_lot_system.spot_management;

import com.ayush.parking_lot_system.parking.Vehicle;

import java.util.Optional;

public interface SpotService {
    public Optional<Spot> searchEmptySpot();

    public Spot fillSpot(Vehicle vehicle, Spot spot);


}
