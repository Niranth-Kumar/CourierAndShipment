package com.spring.couriorAndShipment.entity;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.couriorAndShipment.enums.ShipmentStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Shipment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer shipmentId;
	@Column(unique = true)
	private String trackingNo;
	private String source;
	private String destination;
	private  double weight;
	@CreationTimestamp
	private LocalDateTime shipmentDateTime;
	private String shipmentDeliveryDate;
	@Enumerated(EnumType.STRING)
	private ShipmentStatus status;
	@JoinColumn(name = "customer_Id")
	@ManyToOne
	private Customer customer;
	@JoinColumn(name = "payment_Id")
	@OneToOne(cascade = CascadeType.ALL)
	private Payment payment;
	@JoinColumn(name = "deliverAgent_Id")
	@ManyToOne
	private DeliverAgent deliverAgent;
	@JoinColumn(name="packageEntity_Id")
	@OneToOne(cascade = CascadeType.ALL)
	private PackageEntity packageEntity;
	@JoinColumn(name="WareHouse_Id")
	@ManyToOne
	private WareHouse wareHouse;
	@JsonIgnore
	@OneToMany(mappedBy = "shipment",cascade = CascadeType.ALL)
	private List<TrackingHistory> trackingHistoty;
	

}
