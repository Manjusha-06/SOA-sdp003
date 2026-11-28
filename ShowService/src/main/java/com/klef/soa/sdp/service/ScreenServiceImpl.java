package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Screen;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.repository.ScreenRepository;

@Service
public class ScreenServiceImpl implements ScreenService {

    @Autowired
    private ScreenRepository screenRepository;

    @Override
    public Screen addScreen(Screen screen) {
        return screenRepository.save(screen);
    }

    @Override
    public List<Screen> getAllScreens() {
        return screenRepository.findAll();
    }

    @Override
    public Screen getScreenById(Long screenId) {

        return screenRepository.findById(screenId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen with ID " + screenId + " not found"));
    }

    @Override
    public Screen updateScreen(Long screenId, Screen screen) {

        Screen existingScreen = screenRepository.findById(screenId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen with ID " + screenId + " not found"));

        existingScreen.setScreenName(screen.getScreenName());
        existingScreen.setTotalSeats(screen.getTotalSeats());

        return screenRepository.save(existingScreen);
    }

    @Override
    public void deleteScreen(Long screenId) {

        Screen existingScreen = screenRepository.findById(screenId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Screen with ID " + screenId + " not found"));

        screenRepository.delete(existingScreen);
    }
}