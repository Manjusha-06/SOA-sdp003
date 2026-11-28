package com.klef.soa.sdp.service;

import java.util.List;
import com.klef.soa.sdp.entity.Shows;

public interface ShowService {

    Shows addShow(Shows show);

    List<Shows> getAllShows();

    Shows getShowById(Long showId);

    Shows updateShow(Long showId, Shows show);

    void deleteShow(Long showId);

    Shows reserveSeats(Long showId, int numberOfSeats);

    Shows releaseSeats(Long showId, int numberOfSeats);

    int getAvailableSeats(Long showId);

    List<Shows> getShowsByScreenId(Long screenId);

    List<Shows> getShowsByMovieId(Long movieId);
}