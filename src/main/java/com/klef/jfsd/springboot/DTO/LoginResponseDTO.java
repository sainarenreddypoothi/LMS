package com.klef.jfsd.springboot.DTO;

import java.util.Set;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDTO {

	private String username;
	private String token;
	private Set<String>roles;
}
