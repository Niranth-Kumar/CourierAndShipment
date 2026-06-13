package com.spring.couriorAndShipment.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.Customer;
import com.spring.couriorAndShipment.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Integer> {
	
	boolean existsByTrackingNo(String trackingNo);
	
	Optional<Shipment> findByTrackingNo(String trackingNo);
	
	List<Shipment> findByCustomerCustomerId(Integer customerId);
	
	Optional<Shipment> findByWareHouseWareHouseId(Integer wareHouseId);
	
	Optional<Shipment> findByDeliverAgentDeliverAgentId(Integer deliverAgentId);
	
	List<Shipment> findBySourceAndDestination(String source,String destination);
	
	List<Shipment> findByShipmentDeliveryDate(String shipmentDeliveryDate);



}
