package com.ayush.parking_lot_system.parking;

import com.ayush.parking_lot_system.exception.SpotNotFoundException;
import com.ayush.parking_lot_system.spot_management.Spot;
import com.ayush.parking_lot_system.spot_management.SpotService;
import org.springframework.stereotype.Service;

@Service
public class ParkingService {
    private SpotService spotService;
    private VehicleRepository vehicleRepository;

    public ParkingService(SpotService spotService, VehicleRepository vehicleRepository) {
        this.spotService = spotService;
        this.vehicleRepository = vehicleRepository;
    }

    public ParkVehicleResponse parkVehicle(ParkVehicleRequest request){
        //search spot
        Spot spot = spotService.searchEmptySpot().
                orElseThrow(() -> new SpotNotFoundException("no empty spot found"));

        Vehicle vehicle = vehicleRepository.save(new Vehicle(request.getPlateNumber()));

        Spot filledSpot = spotService.fillSpot(
                vehicle,
                spot
        );

        return new ParkVehicleResponse(filledSpot.getVehicle().getPlateNumber(), filledSpot.getName());
    }
}
