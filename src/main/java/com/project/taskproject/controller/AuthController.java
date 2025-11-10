package com.project.taskproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.taskproject.payload.LoginDto;
import com.project.taskproject.payload.UserDto;
import com.project.taskproject.security.jwt.JWTutils;
import com.project.taskproject.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	@Autowired
     private AuthenticationManager authenticationManager;
	
	@Autowired
	private JWTutils jwTutils;
	
	@Autowired
	private UserService userService;
	//POST  store the user in the DB
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> createUser(@RequestBody UserDto userdto) {
		System.out.println("1");
		return new ResponseEntity<UserDto>(userService.createUser(userdto), HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> loginUser(@RequestBody LoginDto loginDto){
		    Authentication authentication = authenticationManager.authenticate(
		    		new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
		
		    SecurityContextHolder.getContext().setAuthentication(authentication);
		    System.out.println("authentication done");
		    String token = jwTutils.generateToken(authentication);
		    
		    System.out.println("JWT tkoken " +token);
		return new ResponseEntity<String>(token, HttpStatus.OK);
	}
	
	
	@GetMapping("/users")
	public ResponseEntity<List<UserDto>> getAllUsers(){
		
		System.out.println("2");
		return new ResponseEntity<List<UserDto>>(userService.getAllUsers(), HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable(name = "userId") Long id){
		
		return new ResponseEntity<String>(userService.deleteUser(id), HttpStatus.OK);
	}
	
	
	
	
}
