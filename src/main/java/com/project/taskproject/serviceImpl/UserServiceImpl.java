package com.project.taskproject.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.project.taskproject.entity.Users;
import com.project.taskproject.exception.UserNotFound;
import com.project.taskproject.payload.UserDto;
import com.project.taskproject.repository.UserRepository;
import com.project.taskproject.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepository userRepo;
    @Autowired
	ModelMapper modelMapper;
    @Autowired
    PasswordEncoder passwordEncoder;
	@Override
	public UserDto createUser(UserDto userDto) {
		// we are storing the password in the encoded in the db; By using the password encoder
		Users user = userDtoToEntity(userDto); //converted to userDto to Users class
		Users savedUser = userRepo.save(user);
		return entityToUserDto(savedUser);
	}
	private Users userDtoToEntity(UserDto userDto) {
		Users user = new Users();
		
		user.setEmail(userDto.getEmail());
		user.setName(userDto.getName());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		
		return user;
	}
	private UserDto entityToUserDto(Users savedUser) {
		
		UserDto dto = new UserDto();
		
		dto.setEmail(savedUser.getEmail());
		dto.setId(savedUser.getId());
		dto.setName(savedUser.getName());
		dto.setPassword(savedUser.getPassword());
		
		
		return dto;
		
	}
	@Override
	public List<UserDto> getAllUsers() {
		System.out.println("3");
		      List<Users> users = userRepo.findAll();
		      if(users.isEmpty()) {
		    	   throw new UserNotFound("there we no users");
		      }else {
		    	 List<UserDto> usersDto = users.stream()
		    			 .map(user -> modelMapper.map(user, UserDto.class)).collect(Collectors.toList());
		    	 return usersDto;
		      }
	}
	@Override
	public String deleteUser(Long id) {
		
		userRepo.deleteById(id);
		return "User deleted successfully";
	}
	
	

}
