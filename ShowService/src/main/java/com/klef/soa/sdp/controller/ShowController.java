package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Shows;
import com.klef.soa.sdp.service.ShowService;

@RestController
@RequestMapping("/shows")
public class ShowController {

    @Autowired
    private ShowService showService;

    @PostMapping("/addShows")
    public ResponseEntity<Shows> addShow(@RequestBody Shows show) {
        Shows savedShow = showService.addShow(show);
        return new ResponseEntity<>(savedShow, HttpStatus.CREATED);
    }

    @GetMapping("/getShows")
    public ResponseEntity<List<Shows>> getAllShows() {
        return new ResponseEntity<>(
                showService.getAllShows(),
                HttpStatus.OK);
    }

    @GetMapping("/displaymovies/{showId}")
    public ResponseEntity<Shows> getShowById(
            @PathVariable Long showId) {

        return new ResponseEntity<>(
                showService.getShowById(showId),
                HttpStatus.OK);
    }

    @PutMapping("/updateShow/{showId}")
    public ResponseEntity<Shows> updateShow(
            @PathVariable Long showId,
            @RequestBody Shows show) {

        return new ResponseEntity<>(
                showService.updateShow(showId, show),
                HttpStatus.OK);
    }

    @DeleteMapping("/delete/{showId}")
    public ResponseEntity<String> deleteShow(
            @PathVariable Long showId) {

        showService.deleteShow(showId);

        return new ResponseEntity<>(
                "Show deleted successfully",
                HttpStatus.OK);
    }

    @PutMapping("/reserveSeatsForShow/{showId}")
    public ResponseEntity<Shows> reserveSeats(
            @PathVariable Long showId,
            @RequestParam int numberOfSeats) {

        return new ResponseEntity<>(
                showService.reserveSeats(showId, numberOfSeats),
                HttpStatus.OK);
    }

    @PutMapping("/releaseSeatsForShow/{showId}")
    public ResponseEntity<Shows> releaseSeats(
            @PathVariable Long showId,
            @RequestParam int numberOfSeats) {

        return new ResponseEntity<>(
                showService.releaseSeats(showId, numberOfSeats),
                HttpStatus.OK);
    }

    @GetMapping("/getAvailableSeatsForShow/{showId}")
    public ResponseEntity<Integer> getAvailableSeats(
            @PathVariable Long showId) {

        return new ResponseEntity<>(
                showService.getAvailableSeats(showId),
                HttpStatus.OK);
    }

    @GetMapping("/getScreens/{screenId}")
    public ResponseEntity<List<Shows>> getShowsByScreenId(
            @PathVariable Long screenId) {

        return new ResponseEntity<>(
                showService.getShowsByScreenId(screenId),
                HttpStatus.OK);
    }

    @GetMapping("/displayMovies/{movieId}")
    public ResponseEntity<List<Shows>> getShowsByMovieId(
            @PathVariable Long movieId) {

        return new ResponseEntity<>(
                showService.getShowsByMovieId(movieId),
                HttpStatus.OK);
    }
}