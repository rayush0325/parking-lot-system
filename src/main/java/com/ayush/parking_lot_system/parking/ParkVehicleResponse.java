package com.ayush.parking_lot_system.parking;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ParkVehicleResponse {
    private String plateNumber;
    private String spotName;
}
