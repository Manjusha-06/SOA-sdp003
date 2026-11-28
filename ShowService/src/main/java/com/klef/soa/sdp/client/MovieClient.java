package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "MovieService")
public interface MovieClient {

    @GetMapping("/movies/{movieId}")
    Object getMovieById(@PathVariable Long movieId);
}