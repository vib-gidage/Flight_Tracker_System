package com.tka.Flight.Tracker.System.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.Flight.Tracker.System.Entity.Flight;
import com.tka.Flight.Tracker.System.Service.FlightService;

@CrossOrigin("http://localhost:5173/")
@RestController
@RequestMapping("/flight-tracker")
public class FlightController {
	
	@Autowired
	private FlightService flightservice;
	
	@GetMapping("/get-all-flights")
	public List<Flight> getAllflights(){
		return flightservice.getAllflights();
		
	}
	
	@PostMapping("/insert-all-flights")
	public List<Flight> insertALLflights(@RequestBody List<Flight> flights){
		return flightservice.insertALLflights(flights);
		
	}
	
	@DeleteMapping("/delete-flights")
	public List<Flight> deleteFlights(@RequestParam int id){
		return flightservice.deleteFlights(id);
		
	}
	
	
	@GetMapping("/get-flights-from-pune")
	public List<Flight> getPuneFlight(){
		return flightservice.getFlightsFromPune();
		
	}
	
	@GetMapping("/get-emirates-flights")
	public List<Flight> getEmiratesFlights(){
		return flightservice.getEmiratesFlights();
		
	}
	
	@GetMapping("/get-banglore-flights")
	public List<Flight> getBangaloreFlights(){
		return flightservice.getBangaloreFlights();
		
	}
	
	@GetMapping("/get-todays-flights")
	public List<Flight> getTodaysFlights(){
		return flightservice.getTodaysFlights();
		
	}

}




