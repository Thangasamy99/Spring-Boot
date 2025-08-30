package com.hotelmanagementapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelmanagementapp.dto.LoginRequestDTO;
import com.hotelmanagementapp.dto.LoginResponseDTO;
import com.hotelmanagementapp.dto.RegisterRequestDTO;
import com.hotelmanagementapp.entity.User;
import com.hotelmanagementapp.service.AuthenticateService;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private AuthenticateService authenticateService;
	
	@PostMapping("/registernormaluser")
	public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDTO registerRequestDTO){
		return ResponseEntity.ok(authenticateService.registerNormalUser(registerRequestDTO));
	}
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		return ResponseEntity.ok(authenticateService.login(loginRequestDTO));
	}
}
