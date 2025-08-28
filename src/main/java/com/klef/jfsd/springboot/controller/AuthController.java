package com.klef.jfsd.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.jfsd.springboot.DTO.LoginRequestDTO;
import com.klef.jfsd.springboot.DTO.LoginResponseDTO;
import com.klef.jfsd.springboot.DTO.RegisterRequestDTO;
import com.klef.jfsd.springboot.entity.User;
import com.klef.jfsd.springboot.service.AuthenticationService;

@RestController
@RequestMapping("auth")
public class AuthController {

	@Autowired
	private AuthenticationService authenticationService;
	
	@PostMapping("registernormaluser")
	public ResponseEntity<User>registerNormalUser( @RequestBody RegisterRequestDTO registerRequestDTO){
		return ResponseEntity.ok(authenticationService.registerNormalUser(registerRequestDTO));
	}
	@PostMapping("login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
		return ResponseEntity.ok(authenticationService.login(loginRequestDTO));
	}
	
}
