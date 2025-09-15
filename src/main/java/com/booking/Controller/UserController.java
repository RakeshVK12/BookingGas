package com.booking.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.Model.User;
import com.booking.Service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usets")
@RequiredArgsConstructor
public class UserController {
	
	private UserService userService;
	
	public ResponseEntity<User> registerUser(@RequestBody @Valid User user){
		return ResponseEntity.status(HttpStatus.CREATED)
				.body(userService.registerUser(user));
	}

	
	public ResponseEntity<User> getById(@RequestBody Long id){
		return ResponseEntity.ok(userService.getById(id));
	}
}
