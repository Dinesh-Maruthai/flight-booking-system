package com.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer> {

	List<Flight> findAll();
	
	List<Flight> findFlightBySourceAndDestination(String source,String destination);
	
	List<Flight> findFlightByAirline(String airline);
}
