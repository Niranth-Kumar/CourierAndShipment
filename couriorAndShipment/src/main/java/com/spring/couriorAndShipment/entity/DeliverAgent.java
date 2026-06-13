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
public class DeliverAgent {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer deliverAgentId;
	private String deliverAgentName;
	@Column(unique = true)
	private Long contact;
	private  String vechileNo;
	private boolean availibiltyStatus;
	private double rating;
	@JsonIgnore
	@OneToMany(mappedBy = "deliverAgent")
	private List<Shipment> shipment;
}
