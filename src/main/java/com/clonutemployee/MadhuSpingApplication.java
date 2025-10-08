package com.clonutemployee;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.clonutemployee.mypac.Laptop;

@SpringBootApplication
public class MadhuSpingApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(MadhuSpingApplication.class, args);
		
		Laptop appleI80 = context.getBean(Laptop.class);
		appleI80.setBrandName("Apple");
		System.out.println(appleI80.toString());
	}

}
