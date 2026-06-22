package com.example.firstproject;

import org.apache.catalina.Context;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstprojectApplication {

	public static void main(String[] args) {
       ApplicationContext context = SpringApplication.run(FirstprojectApplication.class, args);
        laptop lapt = context.getBean(laptop.class);
        lapt.build();
	}
}
