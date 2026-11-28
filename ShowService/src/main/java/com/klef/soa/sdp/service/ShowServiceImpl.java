package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.klef.soa.sdp.entity.Screen;
import com.klef.soa.sdp.entity.Shows;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.ScreenRepository;
import com.klef.soa.sdp.repository.ShowRepository;

@Service
public class ShowServiceImpl implements ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Override
    public Shows addShow(Shows show) {

        Screen screen = screenRepository.findById(show.getScreenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen with ID " + show.getScreenId() + " not found"));

        show.setAvailableSeats(screen.getTotalSeats());

        return showRepository.save(show);
    }

    @Override
    public List<Shows> getAllShows() {
        return showRepository.findAll();
    }

    @Override
    public Shows getShowById(Long showId) {
        return showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));
    }

    @Override
    public Shows updateShow(Long showId, Shows show) {

        Shows existingShow = showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));

        existingShow.setMovieId(show.getMovieId());
        existingShow.setScreenId(show.getScreenId());
        existingShow.setShowDate(show.getShowDate());
        existingShow.setStartTime(show.getStartTime());
        existingShow.setEndTime(show.getEndTime());
        existingShow.setTicketPrice(show.getTicketPrice());
        existingShow.setShowStatus(show.getShowStatus());

        return showRepository.save(existingShow);
    }

    @Override
    public void deleteShow(Long showId) {

        Shows existingShow = showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));

        showRepository.delete(existingShow);
    }

    @Override
    @Transactional
    public Shows reserveSeats(Long showId, int numberOfSeats) {

        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException(
                    "Number of seats must be greater than 0");
        }

        Shows show = showRepository.findByIdForUpdate(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));

        if (show.getAvailableSeats() < numberOfSeats) {
            throw new IllegalArgumentException(
                    "Not enough seats available");
        }

        show.setAvailableSeats(
                show.getAvailableSeats() - numberOfSeats);

        return showRepository.save(show);
    }

    @Override
    @Transactional
    public Shows releaseSeats(Long showId, int numberOfSeats) {

        if (numberOfSeats <= 0) {
            throw new IllegalArgumentException(
                    "Number of seats must be greater than 0");
        }

        Shows show = showRepository.findByIdForUpdate(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));

        Screen screen = screenRepository.findById(show.getScreenId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen with ID " + show.getScreenId() + " not found"));

        int newAvailableSeats =
                show.getAvailableSeats() + numberOfSeats;

        if (newAvailableSeats > screen.getTotalSeats()) {
            throw new IllegalArgumentException(
                    "Released seats exceed total screen capacity");
        }

        show.setAvailableSeats(newAvailableSeats);

        return showRepository.save(show);
    }

    @Override
    public int getAvailableSeats(Long showId) {

        Shows show = showRepository.findById(showId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Show with ID " + showId + " not found"));

        return show.getAvailableSeats();
    }

    @Override
    public List<Shows> getShowsByScreenId(Long screenId) {

        if (!screenRepository.existsById(screenId)) {
            throw new ResourceNotFoundException(
                    "Screen with ID " + screenId + " not found");
        }

        return showRepository.findByScreenId(screenId);
    }

    @Override
    public List<Shows> getShowsByMovieId(Long movieId) {
        return showRepository.findByMovieId(movieId);
    }
}