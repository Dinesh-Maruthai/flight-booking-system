package com.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.dao.FlightDao;
import com.flightbooking.entity.Flight;
import com.flightbooking.exception.IdNotFoundException;
import com.flightbooking.exception.NoRecordFoundException;
import com.flightbooking.repository.ResponseStructure;

@Service
public class FlightService {

	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight)
	{
		flightDao.addFlight(flight);
		
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		response.setData(flight);
		response.setMessage("flight added successfully!!!");
		response.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlight ()
	{
		List<Flight> flights = flightDao.getAllFlights();
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		response.setData(flights);
		response.setMessage("All flights");
		response.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(int id)
	{
		Optional<Flight> flight = flightDao.getFlightById(id);
		
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		
		if(flight.isPresent())
		{
			//response.setData(flight.get());
			response.setMessage("flight record by id");
			response.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
		}
		else
			throw new IdNotFoundException("Id "+id+" not found in the database");
		
		
	}

	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(String source,String destination) {
		List records = flightDao.getFlightBySourceAndDestination(source, destination);
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		
		if(!records.isEmpty())
		{
			response.setData(records);
			response.setMessage("List of Available  flights");
			response.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Flight>>> (response,HttpStatus.OK);
		}
		else
			throw new NoRecordFoundException("No record found by this "+source+"and"+destination);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirline(String airline)
	{
		List record = flightDao.getFlightByAirline(airline);
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		
		if(!record.isEmpty())
		{
			response.setData(record);
			response.setMessage("");
			response.setStatusCode(HttpStatus.OK.value());
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordFoundException("Record not found");
	}
}

