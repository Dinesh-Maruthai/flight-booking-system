package com.flightbooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{

}