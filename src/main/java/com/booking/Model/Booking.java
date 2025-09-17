package com.booking.Model;

import java.time.LocalDate;

import com.booking.enums.BookingStatus;
import com.booking.enums.TimeSlot;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;

public class Booking {
	
	private String bookingId;
	
	private User userId;
	private Supplier supplierId;
	private Cylinder cylinderId;
	
	private int quantity;
	
	private TimeSlot timeSlot;
	
	private BookingStatus bookingStatus;
	
	@OneToOne(mappedBy = "booking" ,cascade = CascadeType.ALL)
	private Bill bill;
	
	private LocalDate bookingAt;
	 
	private Delivery delivery; 

}
