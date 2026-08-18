package com.example.EmployeeProject.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.EmployeeProject.dto.RegisterRequest;
import com.example.EmployeeProject.dto.VerifyOtpRequest;
import com.example.EmployeeProject.entity.User;
import com.example.EmployeeProject.exception.EmailAlreadyExistsException;
import com.example.EmployeeProject.exception.EmailSendException;
import com.example.EmployeeProject.repository.UserRepository;
import com.example.EmployeeProject.util.OtpGenerator;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmailService emailService;
    private PasswordEncoder passwordEncoder;
    
    
    
	public UserService(UserRepository userRepository, EmailService emailService, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.emailService = emailService;
		this.passwordEncoder = passwordEncoder;
	}



	public String register(RegisterRequest request) {
	    Optional<User> ou = userRepository.findByEmail(request.getEmail());
	    if (ou.isPresent()) {
	        throw new EmailAlreadyExistsException("Email already exists");
	    }
	    User user = new User();
	    user.setName(request.getName());
	    user.setEmail(request.getEmail());
	    user.setPassword(passwordEncoder.encode(request.getPassword()));
	    user.setRole("USER");
	    user.setVerified(false);

	    String otp = OtpGenerator.generateotp();
	    user.setOtp(otp);
	    user.setOtpExpiryTime(LocalDateTime.now().plusMinutes(2));
	    userRepository.save(user);

	    try {
	        emailService.sentOtp(request.getEmail(), otp);
	    } catch (Exception e) {
	        throw new EmailSendException("Failed to send OTP email", e);
	    }

	    return "Please check your email to verify your account.";
	}
}
//    public String verifyOtp(VerifyOtpRequest request) {
//
//        Optional<User> optional = userRepository.findByEmail(request.getEmail());
//
//        if (optional.isEmpty()) {
//            return "User not found";
//        }
//
//        User user = optional.get();
//
//        if (user.isVerified()) {
//            return "Email already verified";
//        }
//
//        if (user.getOtpExpiryTime().isBefore(LocalDateTime.now())) {
//            return "OTP has expired";
//        }
//
//        if (!user.getOtp().equals(request.getOtp())) {
//            return "Invalid OTP";
//        }
//
//        user.setVerified(true);
//        user.setOtp(null);
//        user.setOtpExpiryTime(null);
//
//        userRepository.save(user);
//
//        return "Email verified successfully";
//    }
//}

