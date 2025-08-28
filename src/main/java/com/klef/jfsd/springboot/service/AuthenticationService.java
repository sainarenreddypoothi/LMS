package com.klef.jfsd.springboot.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.klef.jfsd.springboot.DTO.LoginRequestDTO;
import com.klef.jfsd.springboot.DTO.LoginResponseDTO;
import com.klef.jfsd.springboot.DTO.RegisterRequestDTO;
import com.klef.jfsd.springboot.entity.User;
import com.klef.jfsd.springboot.repository.UserRepository;

@Service
public class AuthenticationService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JWTService jwtService;
	
	public User registerNormalUser( RegisterRequestDTO registerRequestDTO) {
		if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
			throw new RuntimeException("Username is exists");
		}
		Set<String>roles = new HashSet<>();
		roles.add("ROLE_USER");
		User user = new User();
		user.setEmail(registerRequestDTO.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
		user.setUsername(registerRequestDTO.getUsername());
		user.setRoles(roles);
		return userRepository.save(user);
	}
	public User registerAdmin(RegisterRequestDTO registerRequestDTO) {
		if(userRepository.findByUsername(registerRequestDTO.getUsername()).isPresent()) {
			throw new RuntimeException("Username is exists");
		}
		Set<String>roles = new HashSet<>();
		roles.add("ROLE_USER");
		roles.add("ROLE_ADMIN");
		User user = new User();
		user.setEmail(registerRequestDTO.getEmail());
		user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
		user.setUsername(registerRequestDTO.getUsername());
		user.setRoles(roles);
		return userRepository.save(user);
	}
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO){
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequestDTO.getUsername() , loginRequestDTO.getPassword())
				
				);
		User user = userRepository.findByUsername(loginRequestDTO.getUsername()).orElseThrow(()-> new RuntimeException("User Doesnt Exists"));
		String token = jwtService.generateToken(user);
		return LoginResponseDTO.builder().token(token).username(user.getUsername()).roles(user.getRoles()).build();
	}

}
