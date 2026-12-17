package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		HelloController controller = new HelloController();
		//String s = controller.hello();
		String s = controller.greetBy();
		System.out.println(s);
	}

}
