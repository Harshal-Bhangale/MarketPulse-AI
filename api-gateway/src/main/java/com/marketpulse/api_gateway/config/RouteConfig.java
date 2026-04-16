package com.marketpulse.api_gateway.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
	private static final Logger log = LoggerFactory.getLogger(RouteConfig.class);

	@Bean
	public RouteLocator routes(RouteLocatorBuilder builder) {
		log.info("Registering API Gateway Routes");
		return builder.routes().route("auth-service", r -> r.path("/auth/**").uri("lb://AUTH-SERVICE"))
				.route("user-service", r -> r.path("/users/**").uri("lb://USER-SERVICE"))
				.route("product-service", r -> r.path("/products/**").uri("lb://PRODUCT-SERVICE"))
				.route("feedback-service", r -> r.path("/feedback/**").uri("lb://FEEDBACK-SERVICE"))
				.route("analysis-service", r -> r.path("/analysis/**").uri("lb://ANALYSIS-SERVICE"))
				.route("insight-service", r -> r.path("/insights/**").uri("lb://INSIGHT-SERVICE"))
				.build();
	}
}