package com.example.EmployeeProject.util;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class OtpGenerator {

	public static String generateotp() {
		Random random = new Random();
		int otp=100000+random.nextInt(900000);
		return String.valueOf(otp);
	}
}
