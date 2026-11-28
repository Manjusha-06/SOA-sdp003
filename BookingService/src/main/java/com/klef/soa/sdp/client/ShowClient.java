package com.klef.soa.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.dto.ShowResponse;

@FeignClient(name = "ShowService")
public interface ShowClient {

    @GetMapping("/shows/displaymovies/{showId}")
    ShowResponse getShowById(
            @PathVariable("showId") Long showId);

    @PutMapping("/shows/reserveSeatsForShow/{showId}")
    ShowResponse reserveSeats(
            @PathVariable("showId") Long showId,
            @RequestParam("numberOfSeats") int numberOfSeats);

    @PutMapping("/shows/releaseSeatsForShow/{showId}")
    ShowResponse releaseSeats(
            @PathVariable("showId") Long showId,
            @RequestParam("numberOfSeats") int numberOfSeats);
    
    @GetMapping("shows/getShows")
    List<ShowResponse> getAllShows();
}