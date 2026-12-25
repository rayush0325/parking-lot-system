package com.ayush.parking_lot_system.parking;

import com.ayush.parking_lot_system.exception.SpotNotFoundException;
import org.springframework.stereotype.Controller;

@Controller
public class ParkingController {
    private final ParkingService parkingService;

    public ParkingController(ParkingService parkingService) {
        this.parkingService = parkingService;
    }

    public String executeCommand(String[] command){
        return parkVehicle(command);
    }

    public String parkVehicle(String[] command){
        ParkVehicleRequest request = new ParkVehicleRequest(command[1]);

        try {
            ParkVehicleResponse response =  parkingService.parkVehicle(request);
            return String.format("PARKED | plate=%s | spot=%s",
                    response.getPlateNumber(),
                    response.getSpotName());
        }catch (SpotNotFoundException exception){
            return String.format("REJECTED | plate=%s | reason=%s",
                    request.getPlateNumber(),
                    exception.getMessage()
                    );
        }


    }
}
