package com.klef.soa.sdp.dto;

import lombok.Data;

@Data
public class ShowResponse {

    private Long showId;
    private Long movieId;
    private Long screenId;
    private double ticketPrice;
    private int availableSeats;
}