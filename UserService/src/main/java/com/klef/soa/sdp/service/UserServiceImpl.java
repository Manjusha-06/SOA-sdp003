package com.klef.soa.sdp.service;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.dto.LoginRequest;
import com.klef.soa.sdp.dto.LoginResponse;
import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.exception.ResourceNotFoundException;
import com.klef.soa.sdp.exception.UnauthorizedException;
import com.klef.soa.sdp.repository.UserRepository;
import com.klef.soa.sdp.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public User addUser(User user) {

        user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {

        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {

        return userRepository.findById(id)
                .orElse(null);
    }

    @Override
    public User updateUser(Long id, User user) {

        User existingUser =
                userRepository.findById(id)
                        .orElse(null);

        if (existingUser != null) {

            existingUser.setName(user.getName());
            existingUser.setEmail(user.getEmail());

            existingUser.setPassword(
                passwordEncoder.encode(
                    user.getPassword()
                )
            );

            existingUser.setContact(user.getContact());
            existingUser.setRole(user.getRole());

            return userRepository.save(existingUser);
        }

        return null;
    }

    @Override
    public void deleteUser(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "User not found with id: " + id
                    )
                );

        userRepository.delete(user);
    }

    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userRepository
                .findByEmail(request.getEmail())
                .orElseThrow(() ->
                    new UnauthorizedException(
                        "Invalid email or password"
                    )
                );

        boolean passwordMatches =
                passwordEncoder.matches(
                    request.getPassword(),
                    user.getPassword()
                );

        if (!passwordMatches) {

            throw new UnauthorizedException(
                "Invalid email or password"
            );
        }

        UserDetails userDetails =
                new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    Collections.singletonList(
                        new SimpleGrantedAuthority(
                            "ROLE_" + user.getRole().name()
                        )
                    )
                );

        String token =
                jwtUtil.generateToken(userDetails);

        return new LoginResponse(token);
    }
}