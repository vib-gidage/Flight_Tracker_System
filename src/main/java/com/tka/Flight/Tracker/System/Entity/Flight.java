package com.tka.Flight.Tracker.System.Entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.stereotype.Component;

@Entity
@Table(name = "flights")
@Component
public class Flight {
			
			    @Id
			    @GeneratedValue(strategy = GenerationType.IDENTITY)
			    private int id;

			    @Column(name = "flight_number", nullable = false)
			    private String flightNumber;

			    @Column(nullable = false)
			    private String source;

			    @Column(nullable = false)
			    private String destination;

			    @Column(name = "departure_time", nullable = false)
			    private LocalDateTime departureTime;

			    @Column(nullable = false)
			    private String airline;

			    // Getters and Setters
			    public int getId() {
			        return id;
			    }

			    public void setId(int id) {
			        this.id = id;
			    }

			    public String getFlightNumber() {
			        return flightNumber;
			    }

			    public void setFlightNumber(String flightNumber) {
			        this.flightNumber = flightNumber;
			    }

			    public String getSource() {
			        return source;
			    }

			    public void setSource(String source) {
			        this.source = source;
			    }

			    public String getDestination() {
			        return destination;
			    }

			    public void setDestination(String destination) {
			        this.destination = destination;
			    }

			    public LocalDateTime getDepartureTime() {
			        return departureTime;
			    }

			    public void setDepartureTime(LocalDateTime departureTime) {
			        this.departureTime = departureTime;
			    }

			    public String getAirline() {
			        return airline;
			    }

			    public void setAirline(String airline) {
			        this.airline = airline;
			    }

				@Override
				public String toString() {
					return "Flight [id=" + id + ", flightNumber=" + flightNumber + ", source=" + source + "]";
				}
			    
			    
			}




