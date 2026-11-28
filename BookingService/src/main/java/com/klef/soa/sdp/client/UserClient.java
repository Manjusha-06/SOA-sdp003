package com.klef.soa.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klef.soa.sdp.configuration.FeignConfig;

@FeignClient(name = "UserService",
             configuration=FeignConfig.class)
public interface UserClient {

    @GetMapping("/users/display/{userId}")
    Object getUserById(
            @PathVariable("userId") Long userId);
}