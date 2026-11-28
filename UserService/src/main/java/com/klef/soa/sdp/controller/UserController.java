package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.entity.User;
import com.klef.soa.sdp.service.UserService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@GetMapping("/test")
	   public String test()
	   {
		   return "Test API Call";
	   }
	   

	@Operation(summary="Add User")	
	@PostMapping("/add")
	public ResponseEntity<User> addUser(@RequestBody User user) {

		return new ResponseEntity<>(userService.addUser(user), HttpStatus.CREATED);
	}

	@Operation(summary="Display All Users")
	@GetMapping("/displayall")
	public ResponseEntity<List<User>> getAllUsers() {

		return ResponseEntity.ok(userService.getAllUsers());
	}

	@Operation(summary="Display User by Id")
	@GetMapping("/display/{id}")
	public ResponseEntity<User> getUserById(@PathVariable Long id) {

		return ResponseEntity.ok(userService.getUserById(id));
	}

	@Operation(summary="Update User by Id")
	@PutMapping("/update/{id}")
	public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {

		return ResponseEntity.ok(userService.updateUser(id, user));
	}

	@Operation(summary="Delete User by Id")
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteUser(@PathVariable Long id) {

		userService.deleteUser(id);

		return ResponseEntity.ok("User deleted successfully.");
	}
}