package com.spring.couriorAndShipment.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	
	boolean existsByEmail(String email);
	
	Optional<Customer> findByEmail(String email);
	
	Optional<Customer> findByContact(long contact);
	
	

}
