package com.tka.Flight.Tracker.System.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.Flight.Tracker.System.Dao.FlightDao;
import com.tka.Flight.Tracker.System.Entity.Flight;

@Service
public class FlightService {
	
	@Autowired
	private FlightDao flightdao;


	public List<Flight> getAllflights() {
		// TODO Auto-generated method stub
		return flightdao.getAllflights();
	}


	public List<Flight> insertALLflights(List<Flight> flights) {
		// TODO Auto-generated method stub
		return flightdao.insertALLflights(flights);
	}


	public List<Flight> getFlightsFromPune() {
		// TODO Auto-generated method stub
		List<Flight> puneflight = flightdao.getFlightsFromPune() ;
		return puneflight.stream()
				.filter(flight-> "pune".equalsIgnoreCase(flight.getSource()))
				.toList();
	}


	public List<Flight> getEmiratesFlights() {
		// TODO Auto-generated method stub
		List<Flight> allflights = flightdao.getAllflights();
		List<Flight> allEmiratesFlights = new ArrayList<>();
		
		for(Flight flight : allflights) {
			if("Emirates".equalsIgnoreCase(flight.getAirline())) {
				allEmiratesFlights.add(flight);
				
			}
		}
		return allEmiratesFlights;
	}


	public List<Flight> getBangaloreFlights() {
		// TODO Auto-generated method stub
		List<Flight> allflights = flightdao.getAllflights();
		List<Flight> allBangaloreFlights = new ArrayList<>();
		
		for(Flight flight : allflights ) {
			if("Bangalore".equalsIgnoreCase(flight.getDestination())) {
				allBangaloreFlights.add(flight);
			}
		}
		return allBangaloreFlights;
	}


	public List<Flight> deleteFlights(int id) {
		// TODO Auto-generated method stub
		return flightdao.deleteFlights(id);
	}


	public List<Flight> getTodaysFlights() {
	    List<Flight> allFlights = flightdao.getAllflights();
	    List<Flight> todaysFlights = new ArrayList<>();

	    LocalDate today = LocalDate.now(); 

	    for (Flight flight : allFlights) {
	        LocalDate flightDate = flight.getDepartureTime().toLocalDate(); // convert to date only

	        if (flightDate.equals(today)) {
	            todaysFlights.add(flight);
	        }
	    }

	    return todaysFlights;
	}


}



