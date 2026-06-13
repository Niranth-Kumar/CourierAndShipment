package com.spring.couriorAndShipment.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.spring.couriorAndShipment.enums.PackageType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class PackageEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer packageEntityId;
	@Enumerated(EnumType.STRING)
	private PackageType packageType;
	private boolean fragile;
	private String dimension;
	@JsonIgnore
	@OneToOne(mappedBy = "packageEntity")
	private Shipment shipment;
	

}
