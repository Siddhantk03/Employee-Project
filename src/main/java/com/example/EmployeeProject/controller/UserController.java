package com.example.EmployeeProject.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.EmployeeProject.dto.RegisterRequest;
import com.example.EmployeeProject.dto.VerifyOtpRequest;
import com.example.EmployeeProject.service.OtpService;
import com.example.EmployeeProject.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private UserService userService;
	private OtpService otpService;

	
	public UserController(UserService userService, OtpService otpService) {
		this.userService = userService;
		this.otpService = otpService;
	}
	@PostMapping("/register")
	public String register(@RequestBody RegisterRequest request ) {		return userService.register(request);
	}

	@PostMapping("/verify")
	public String verifyotp(@RequestBody VerifyOtpRequest request) {
	    return otpService.verifyotp(request);
	}
}

