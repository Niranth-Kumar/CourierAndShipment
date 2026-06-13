package com.spring.couriorAndShipment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.WareHouse;

public interface WareHouseRepository extends JpaRepository<WareHouse, Integer> {
	
	boolean existsByContact(Long contact);
	
	List<WareHouse>  getByWareHouseLocation(String wareHouseLocation);
	
	List<WareHouse> findByCapacityGreaterThan(double capacity);
}
