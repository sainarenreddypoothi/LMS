package com.klef.jfsd.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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
@RequestMapping("admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
	@Autowired
	private AuthenticationService authenticationService;
	
	@PostMapping("registeradmin")
	public ResponseEntity<User>registerAdmin(@RequestBody RegisterRequestDTO registerRequestDTO) {
		return ResponseEntity.ok(authenticationService.registerAdmin(registerRequestDTO));
	}
	
	
	

}
