package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.ShowResponse;
import com.klef.soa.sdp.entity.Booking;

public interface BookingService {

    Booking addBooking(Booking booking);

    List<Booking> getAllBookings();

    Booking getBookingById(Long bookingId);

    List<Booking> getBookingsByUserId(Long userId);

    List<Booking> getBookingsByShowId(Long showId);

    Booking cancelBooking(Long bookingId);
    
    List<ShowResponse> getAllShowsFromShowService();
}