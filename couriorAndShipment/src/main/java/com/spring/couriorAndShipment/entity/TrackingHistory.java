package com.spring.couriorAndShipment.entity;

import java.io.ObjectInputFilter.Status;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.couriorAndShipment.enums.ShipmentStatus;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class TrackingHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer TrackingHistoryId;
	private String location;
	private String remarks;
	@Enumerated(EnumType.STRING)
	private ShipmentStatus status;
	@JoinColumn(name = "Shipment_Id")
	@JsonIgnore
	@ManyToOne
	private Shipment shipment;
}
