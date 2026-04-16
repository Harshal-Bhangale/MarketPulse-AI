package com.marketpulse.api_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
/*
One Line Summary -
Gateway authenticates WHO you are and WHAT role you have.
Microservices only decide WHAT you are allowed to do.
 */

@SpringBootApplication
public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}

}
