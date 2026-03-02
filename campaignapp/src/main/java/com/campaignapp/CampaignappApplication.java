package com.campaignapp;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.campaignapp.repository.UserRepository;

@SpringBootApplication
public class CampaignappApplication {

	public static void main(String[] args) {
		SpringApplication.run(CampaignappApplication.class, args);
	}
	
	@Bean
	CommandLineRunner test(UserRepository repo)
	{

		return args -> {
            long count = repo.count();
            System.out.println("User table count = " + count);
        };

	}
	
}
