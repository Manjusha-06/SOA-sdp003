package com.klef.soa.sdp.test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.klef.soa.sdp.repository.UserRepository;
import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.entity.UserRole;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Test
    void testFindByEmail() {

        User user = new User();
        user.setUserId(7L);
        user.setName("test");
        user.setEmail("test@gmail.com");
        user.setContact("9876543210");
        user.setRole(UserRole.USER);

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        Optional<User> result =
                userRepository.findByEmail("test@gmail.com");

        assertTrue(result.isPresent());
        assertEquals("test@gmail.com", result.get().getEmail());
        assertEquals(7L, result.get().getUserId());

        System.out.println("TEST 1 PASSED: Find user by email");
    }

    @Test
    void testFindByEmailNotFound() {

        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());

        Optional<User> result =
                userRepository.findByEmail("unknown@gmail.com");

        assertFalse(result.isPresent());

        System.out.println("TEST 2 PASSED: User not found");
    }

    @Test
    void testFindUserById() {

        User user = new User();
        user.setUserId(7L);
        user.setName("test");
        user.setEmail("test@gmail.com");
        user.setContact("9876543210");
        user.setRole(UserRole.USER);

        when(userRepository.findById(7L))
                .thenReturn(Optional.of(user));

        Optional<User> result =
                userRepository.findById(7L);

        assertTrue(result.isPresent());
        assertEquals(7L, result.get().getUserId());
        assertEquals("test", result.get().getName());

        System.out.println("TEST 3 PASSED: Find user by ID");
    }
}
