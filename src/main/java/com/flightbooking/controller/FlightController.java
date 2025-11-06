package com.flightbooking.controller;

import java.net.ResponseCache;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.entity.Flight;
import com.flightbooking.repository.ResponseStructure;
import com.flightbooking.service.FlightService;

@RestController
@RequestMapping("home/flight")
public class FlightController {

	@Autowired
	private FlightService service;
	
	@PostMapping("/addFlight")
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight)
	{
		return  service.addFlight(flight);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<ResponseStructure<List<Flight>>> getAll()
	{
		return service.getAllFlight();
	}
	
	@GetMapping("getFlight/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable int id)
	{
		return service.getFlightById(id);
	}
	
	@GetMapping("getFlight/{Source}/{Destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(@PathVariable String Source,@PathVariable String Destination)
	{
		return service.getFlightBySourceAndDestination(Source,Destination);
	}
	
	
}
