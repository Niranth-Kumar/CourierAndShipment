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
public class WareHouse {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer wareHouseId;
	private String wareHousename;
	private String wareHouseLocation;
	private double capacity;
	@Column(unique = true)
	private long contact;
	@JsonIgnore
	@OneToMany(mappedBy = "wareHouse")
	private List<Shipment> shipment;
}
