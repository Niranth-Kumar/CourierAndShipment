package com.spring.couriorAndShipment.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.couriorAndShipment.entity.TrackingHistory;
import com.spring.couriorAndShipment.enums.ShipmentStatus;

public interface TrackingHistoryRepository extends JpaRepository<TrackingHistory, Integer>{
	
	Optional<TrackingHistory> findByShipmentTrackingNo(String trackingNo );
	
	List<TrackingHistory>findByStatus(ShipmentStatus status);
	
	List<TrackingHistory> findByShipmentShipmentId(Integer shipmentId);
}
