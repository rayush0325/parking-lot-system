package com.ayush.parking_lot_system;

import com.ayush.parking_lot_system.parking.ParkingController;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class ParkingLotSystemApplication {

	public static void main(String[] args) {
		ApplicationContext applicationContext = SpringApplication.run(ParkingLotSystemApplication.class, args);


		String[] command = args;
		String output = null;

		if (command[0].equalsIgnoreCase("park")){
			ParkingController parkingController = applicationContext.getBean(ParkingController.class);
			output = parkingController.executeCommand(command);
		}

		System.out.println("\n-------------------------------------------------------------------------------------------\n");
		System.out.println(output);
		System.out.println("\n-------------------------------------------------------------------------------------------\n");


	}

}
