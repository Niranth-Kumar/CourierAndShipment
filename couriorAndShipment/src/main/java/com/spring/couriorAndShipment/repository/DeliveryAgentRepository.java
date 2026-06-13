package com.spring.couriorAndShipment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.DeliverAgent;

public interface DeliveryAgentRepository extends JpaRepository<DeliverAgent, Integer>{
	
	boolean existsByContact(Long contact);
	
	boolean existsByVechileNo(String vechileNo);

	Optional<DeliverAgent> findByVechileNo(String vechileNo);
	
	Optional<DeliverAgent> findByContact(long contact);
	
	List<DeliverAgent> findByRatingGreaterThan(double rating);
	

	
}
