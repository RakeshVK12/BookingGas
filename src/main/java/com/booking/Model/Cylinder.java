package com.booking.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class Cylinder {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cylinderId;
	
	@Enumerated(EnumType.STRING)
	private String cylinderType;
	private double price;
	private double weight;
	private double totalStock;
	
	
	
}
