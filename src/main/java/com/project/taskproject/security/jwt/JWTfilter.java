package com.project.taskproject.security.jwt;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.project.taskproject.security.config.CustomUserDetailservice;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JWTfilter extends OncePerRequestFilter {

	@Autowired
	CustomUserDetailservice userDetailservice;
	
	@Autowired
	JWTutils jwTutils;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String token = null;
		String username = null;
		String headerToken = request.getHeader("Authorization");
		
		if(headerToken != null && headerToken.startsWith("Bearer ")) {
			
			token = headerToken.substring(7);
			username = jwTutils.getEmailFromToken(token);
		}else {
			filterChain.doFilter(request, response);
		}
		
		if(username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
			
			    UserDetails userdetails = userDetailservice.loadUserByUsername(username);
			    
			    if(jwTutils.validateToken(token)) {
			    	
			    	UsernamePasswordAuthenticationToken authentication = 
			    			new UsernamePasswordAuthenticationToken(userdetails, null,userdetails.getAuthorities());
			    	SecurityContextHolder.getContext().setAuthentication(authentication);
			    }
			    
		}
		
		filterChain.doFilter(request, response);
	}
	
	

}
