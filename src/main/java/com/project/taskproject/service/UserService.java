package com.project.taskproject.service;

import java.util.List;

import com.project.taskproject.payload.UserDto;

public interface UserService {

	//post the details in the DB
	public UserDto createUser(UserDto userDto);

	public List<UserDto> getAllUsers();
	
	public String deleteUser(Long id);
	
}
