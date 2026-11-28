package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.ShowResponse;
import com.klef.soa.sdp.entity.Booking;
import com.klef.soa.sdp.service.BookingService;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/addbooking")
    public ResponseEntity<Booking> addBooking(
            @RequestBody Booking booking) {

        Booking savedBooking =
                bookingService.addBooking(booking);

        return new ResponseEntity<>(
                savedBooking,
                HttpStatus.CREATED);
    }

    @GetMapping("/getbookings")
    public ResponseEntity<List<Booking>> getAllBookings() {

        return new ResponseEntity<>(
                bookingService.getAllBookings(),
                HttpStatus.OK);
    }

    @GetMapping("/{bookingId}")
    public ResponseEntity<Booking> getBookingById(
            @PathVariable Long bookingId) {

        return new ResponseEntity<>(
                bookingService.getBookingById(bookingId),
                HttpStatus.OK);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUserId(
            @PathVariable Long userId) {

        return new ResponseEntity<>(
                bookingService.getBookingsByUserId(userId),
                HttpStatus.OK);
    }

    @GetMapping("/shows/{showId}")
    public ResponseEntity<List<Booking>> getBookingsByShowId(
            @PathVariable Long showId) {

        return new ResponseEntity<>(
                bookingService.getBookingsByShowId(showId),
                HttpStatus.OK);
    }

    @PutMapping("/{bookingId}/cancel")
    public ResponseEntity<Booking> cancelBooking(
            @PathVariable Long bookingId) {

        return new ResponseEntity<>(
                bookingService.cancelBooking(bookingId),
                HttpStatus.OK);
    }
    
    @GetMapping("/shows/getShows")
    public ResponseEntity<List<ShowResponse>> getshows()
    {
    	return new ResponseEntity<>(bookingService.getAllShowsFromShowService(),HttpStatus.OK);
    }
}