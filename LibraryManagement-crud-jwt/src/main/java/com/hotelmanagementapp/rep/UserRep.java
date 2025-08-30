package com.hotelmanagementapp.rep;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelmanagementapp.entity.User;

public interface UserRep extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);
	
}
