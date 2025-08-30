package com.hotelmanagementapp.jwt;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hotelmanagementapp.rep.UserRep;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{

	@Autowired
	private final JwtService jwtService;
	
	@Autowired
	private final UserRep userRep;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		final String authHeader= request.getHeader("Authorization");
		final String jwtToken;
		final String username;
		
		// Check if Authorization header is present and starts with "Bearer"
		if(authHeader ==null || !authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request, response);
			return;
		}
		
		//Extract Jwt token from header
		jwtToken =authHeader.substring(7);
		username=jwtService.extractUsername(jwtToken);
		
		//check if we have username and no authorization exist yet
		if(username != null  && SecurityContextHolder.getContext().getAuthentication()== null) {
			var userDetails = userRep.findByUsername(username)
					.orElseThrow(()-> new RuntimeException("User not found"));
			
			//validate the token
			if(jwtService.isTokenValid(jwtToken, userDetails)) {
				//create the authentication with user roles
				List<SimpleGrantedAuthority> authorities=userDetails.getRoles()
						.stream()
						.map(SimpleGrantedAuthority:: new )
						.collect(Collectors.toList());
				
				UsernamePasswordAuthenticationToken authToken= new UsernamePasswordAuthenticationToken(
						userDetails, null, authorities
						);
				
				//set authentication details
				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				
				//update security context with authentication
				SecurityContextHolder.getContext().setAuthentication(authToken);
			}
			
		}
		filterChain.doFilter(request, response);
		
	}
}
