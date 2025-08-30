package com.hotelmanagementapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.hotelmanagementapp.rep.UserRep;

@Service
public class CustomerDetailService implements UserDetailsService{
	
	@Autowired
	private UserRep userRep;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return userRep.findByUsername(username).orElseThrow(()-> new RuntimeException("User not found"));
	}

	
	
}
