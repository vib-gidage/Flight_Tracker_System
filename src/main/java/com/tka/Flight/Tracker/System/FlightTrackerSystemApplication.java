package com.tka.Flight.Tracker.System;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FlightTrackerSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlightTrackerSystemApplication.class, args);
		System.err.println("Flight Tracker System Application Started Successfully.");
	}

}
