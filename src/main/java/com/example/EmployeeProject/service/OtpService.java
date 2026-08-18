package com.example.EmployeeProject.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.EmployeeProject.dto.VerifyOtpRequest;
import com.example.EmployeeProject.entity.User;
import com.example.EmployeeProject.exception.EmailAlreadyVerifiedException;
import com.example.EmployeeProject.exception.InvalidOtpException;
import com.example.EmployeeProject.exception.OtpExpiredException;
import com.example.EmployeeProject.exception.UserNotFoundException;
import com.example.EmployeeProject.repository.UserRepository;

@Service
public class OtpService {

	
	private UserRepository userRepository;

	public OtpService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public String verifyotp(VerifyOtpRequest request) {
	    User user = userRepository.findByEmail(request.getEmail())
	            .orElseThrow(() -> new UserNotFoundException("User not found"));

	    if (user.isVerified()) {
	        throw new EmailAlreadyVerifiedException("Email already verified");
	    }

	    if (user.getOtp() == null || user.getOtpExpiryTime() == null) {
	        throw new InvalidOtpException("No OTP found. Please register again or request a new OTP.");
	    }

	    if (user.getOtpExpiryTime().isBefore(LocalDateTime.now())) {
	        throw new OtpExpiredException("OTP has expired");
	    }

	    if (!user.getOtp().equals(request.getOtp())) {
	        throw new InvalidOtpException("Invalid OTP");
	    }

	    user.setVerified(true);
	    user.setOtp(null);
	    user.setOtpExpiryTime(null);
	    userRepository.save(user);

	    return "Email verified successfully";
	}
}
