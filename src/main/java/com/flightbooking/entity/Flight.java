package com.flightbooking.entity;

import java.time.LocalTime;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Flight {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String airline;
	private String source;
	private String destination;
	private Date departTime;
	private LocalTime arrivalTime;
	private int totalSeats;
	private int price;
	
	@OneToMany(cascade = CascadeType.ALL)
	private List<Booking> booking;
}
