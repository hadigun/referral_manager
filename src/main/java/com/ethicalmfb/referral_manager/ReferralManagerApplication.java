package com.ethicalmfb.referral_manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ReferralManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReferralManagerApplication.class, args);
	}

}
