package org.dnyanyog.controller;

import org.dnyanyog.dto.LoginRequest;
import org.dnyanyog.dto.LoginResponse;
import org.dnyanyog.dto.SignupRequest;
import org.dnyanyog.dto.SignupResponse;
import org.dnyanyog.services.LoginService;
import org.dnyanyog.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
	
	@Autowired
	UsersService userService;
	
	@Autowired
	LoginService loginService;
	
	@PostMapping(path = "auth/signup")
	public SignupResponse addUser(@RequestBody SignupRequest request)
	{
		return userService.addUser(request);
	}
	
	@PostMapping(path = "auth/login")
	public LoginResponse validate(@RequestBody LoginRequest request)
	{
		return loginService.validate(request);
	}

}
