package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.LoginResponse;
import com.klef.soa.sdp.entity.User;

public interface UserService {

    User addUser(User user);

    List<User> getAllUsers();

    User getUserById(Long id);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

    LoginResponse login(LoginRequest request);
}