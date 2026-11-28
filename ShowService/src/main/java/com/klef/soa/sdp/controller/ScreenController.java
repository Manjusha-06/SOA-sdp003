package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.soa.sdp.entity.Screen;
import com.klef.soa.sdp.service.ScreenService;

@RestController
@RequestMapping("/screens")
public class ScreenController {

    @Autowired
    private ScreenService screenService;

    @PostMapping("/addScreens")
    public ResponseEntity<Screen> addScreen(@RequestBody Screen screen) {

        Screen savedScreen = screenService.addScreen(screen);

        return new ResponseEntity<>(savedScreen, HttpStatus.CREATED);
    }

    @GetMapping("/getAllScreens")
    public ResponseEntity<List<Screen>> getAllScreens() {

        return new ResponseEntity<>(
                screenService.getAllScreens(),
                HttpStatus.OK
        );
    }

    @GetMapping("/screenBy/{screenId}")
    public ResponseEntity<Screen> getScreenById(
            @PathVariable Long screenId) {

        return new ResponseEntity<>(
                screenService.getScreenById(screenId),
                HttpStatus.OK
        );
    }

    @PutMapping("/updateBy/{screenId}")
    public ResponseEntity<Screen> updateScreen(
            @PathVariable Long screenId,
            @RequestBody Screen screen) {

        return new ResponseEntity<>(
                screenService.updateScreen(screenId, screen),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/deleteBy/{screenId}")
    public ResponseEntity<String> deleteScreen(
            @PathVariable Long screenId) {

        screenService.deleteScreen(screenId);

        return new ResponseEntity<>(
                "Screen deleted successfully",
                HttpStatus.OK
        );
    }
}