package com.project.taskproject.security.config;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.project.taskproject.entity.Users;
import com.project.taskproject.repository.UserRepository;

@Service
public class CustomUserDetailservice implements UserDetailsService {

	@Autowired
	UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Users dbUser = userRepository.findByEmail(username).orElseThrow(
				() -> new UsernameNotFoundException("User is not present in the database"));
		Set<String> roles = new HashSet<>();
		roles.add("ROLE_ADMIN");
		roles.add("ROLE_USER");
		
		return User.builder()
				.username(dbUser.getEmail())
				.password(dbUser.getPassword())
				.authorities(getAuthorities(roles))
				.build();
	}
	
	public Collection<? extends GrantedAuthority> getAuthorities(Set<String> roles){
		
		return roles.stream().map(
				role -> new SimpleGrantedAuthority(role))
				.collect(Collectors.toList());
	}

}
