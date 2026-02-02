package com.example.firstrestservice;

import org.apache.log4j.BasicConfigurator;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Profile;

@EnableFeignClients
@SpringBootApplication
@ComponentScan(basePackages = {"com.example.firstrestservice"})
public class FirstrestserviceApplication {
	{
		BasicConfigurator.configure();
	}
	public static void main(String[] args) {
		SpringApplication.run(FirstrestserviceApplication.class, args);
	}

}
