package com.klef.soa.sdp.service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.ShowClient;
import com.klef.soa.sdp.dto.ShowResponse;
import com.klef.soa.sdp.client.UserClient;
import com.klef.soa.sdp.entity.Booking;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.BookingRepository;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

	@Autowired
	private BookingRepository bookingRepository;

	@Autowired
	private final ShowClient showClient;

	@Autowired
	private UserClient userClient;

	@Override
	public Booking addBooking(Booking booking) {

		userClient.getUserById(booking.getUserId());

		ShowResponse show = showClient.getShowById(booking.getShowId());

		int numberOfSeats = booking.getSeatNumbers().split(",").length;

		booking.setNumberOfSeats(numberOfSeats);

		showClient.reserveSeats(booking.getShowId(), numberOfSeats);

		double totalAmount = numberOfSeats * show.getTicketPrice();

		booking.setTotalAmount(totalAmount);

		booking.setBookingDate(LocalDateTime.now());

		booking.setBookingStatus("CONFIRMED");

		return bookingRepository.save(booking);
	}

	@Override
	public List<Booking> getAllBookings() {
		return bookingRepository.findAll();
	}

	@Override
	public Booking getBookingById(Long bookingId) {

		return bookingRepository.findById(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking with ID " + bookingId + " not found"));
	}

	@Override
	public List<Booking> getBookingsByUserId(Long userId) {
		return bookingRepository.findByUserId(userId);
	}

	@Override
	public List<Booking> getBookingsByShowId(Long showId) {
		return bookingRepository.findByShowId(showId);
	}

	@Override
	public Booking cancelBooking(Long bookingId) {

		Booking booking = bookingRepository.findById(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking with ID " + bookingId + " not found"));

		if ("CANCELLED".equalsIgnoreCase(booking.getBookingStatus())) {

			throw new IllegalArgumentException("Booking is already cancelled");
		}

		showClient.releaseSeats(booking.getShowId(), booking.getNumberOfSeats());

		booking.setBookingStatus("CANCELLED");

		return bookingRepository.save(booking);
	}

	@Override
	@CircuitBreaker(name="ShowService",
	      fallbackMethod="ShowServiceFallBack"
			)
	
	public List<ShowResponse> getAllShowsFromShowService() {
		
		return showClient.getAllShows();
		
	}
	public List<ShowResponse> ShowServiceFallBack(Throwable throwable)
	{
		System.out.println("----");
		System.out.println("Show Service is unavailable!");
		System.out.println("Circuit Breaker Fallback executed.");
		System.out.println("----");
		return Collections.emptyList();
	}
}