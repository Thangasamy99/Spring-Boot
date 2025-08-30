package com.hotelmanagementapp.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.hotelmanagementapp.dto.LoginRequestDTO;
import com.hotelmanagementapp.dto.LoginResponseDTO;
import com.hotelmanagementapp.dto.RegisterRequestDTO;
import com.hotelmanagementapp.entity.User;
import com.hotelmanagementapp.jwt.JwtService;
import com.hotelmanagementapp.rep.UserRep;

@Service
public class AuthenticateService {
	
	
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private UserRep userRep;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	public User registerNormalUser(RegisterRequestDTO registerRequestDTO) {
		// TODO Auto-generated method stub
		if(userRep.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
			throw new RuntimeException("User already registered");
		}
		Set<String> roles=new HashSet<String>();
		roles.add("ROLE_USER");
		
		User user=new User();
		user.setUsername(registerRequestDTO.getUsername());
		user.setEmail(registerRequestDTO.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
		user.setRoles(roles);
		
		return userRep.save(user);
	}

	

	public User registerAdminUser(RegisterRequestDTO registerRequestDTO) {
		// TODO Auto-generated method stub
		if(userRep.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
			throw new RuntimeException("User already registered");
		}
		Set<String> roles=new HashSet<String>();
		roles.add("ROLE_USER");
		roles.add("ROLE_ADMIN");
		
		User user=new User();
		user.setUsername(registerRequestDTO.getUsername());
		user.setEmail(registerRequestDTO.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
		user.setRoles(roles);
		return userRep.save(user);
	}
	
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
		// TODO Auto-generated method stub
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername(), loginRequestDTO.getPassword())
				);
		User user=userRep.findByUsername(loginRequestDTO.getUsername())
				.orElseThrow(()-> new RuntimeException("user not found"));
		
		String token=jwtService.generateToken(user);
		
		return LoginResponseDTO.builder()
				.token(token)
				.username(user.getUsername())
				.roles(user.getRoles()).build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
