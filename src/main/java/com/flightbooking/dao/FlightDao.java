package com.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flightbooking.entity.Flight;
import com.flightbooking.repository.FlightRepository;

@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepo;
	
	public Flight addFlight(Flight flight)
	{
		return flightRepo.save(flight);
	}
	
	public List<Flight> getAllFlights()
	{
		return flightRepo.findAll();
	}
	
	public Optional<Flight> getFlightById(int id)
	{
		return flightRepo.findById(id);
	}
	
	public List<Flight> getFlightBySourceAndDestination(String s,String d)
	{
		return flightRepo.findFlightBySourceAndDestination(s, d);
	}
	
	public List<Flight> getFlightByAirline(String airline)
	{
		return flightRepo.findFlightByAirline(airline);
	}
}
