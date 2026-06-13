package com.spring.couriorAndShipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.Payment;

public interface PaymentRepository  extends JpaRepository<Payment, Integer>{

}
