package com.klef.soa.sdp.entity;

import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shows {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long showId;

	private Long movieId;
	private Long screenId;
	private LocalDateTime showDate;
	private LocalTime startTime;
	private LocalTime endTime;
	private Integer availableSeats = 0;
	private double ticketPrice;
	private String showStatus;
}