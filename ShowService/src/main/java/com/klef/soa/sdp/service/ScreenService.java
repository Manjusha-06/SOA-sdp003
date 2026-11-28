package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Screen;

public interface ScreenService {

    Screen addScreen(Screen screen);

    List<Screen> getAllScreens();

    Screen getScreenById(Long screenId);

    Screen updateScreen(Long screenId, Screen screen);

    void deleteScreen(Long screenId);
}