package com.spring.couriorAndShipment.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class Customer {
	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private Integer customerId;
	private String name;
	@Column(unique = true)
	private String email;
	@Column(unique = true)
	private long contact;
	private String address;
	@JsonIgnore
	@OneToMany(mappedBy="customer")
	private List<Shipment> shipment;
	

}
