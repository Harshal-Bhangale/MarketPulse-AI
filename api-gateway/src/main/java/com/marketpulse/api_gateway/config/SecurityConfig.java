package com.marketpulse.api_gateway.config;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
public class SecurityConfig {

	private static final Logger log = LoggerFactory.getLogger(SecurityConfig.class);

	@Bean
	public SecurityWebFilterChain filterChain(ServerHttpSecurity http) {
		log.info("SecurityConfig initialized: All routes allowed");
		http.csrf(ServerHttpSecurity.CsrfSpec::disable).authorizeExchange(ex ->
				ex.anyExchange().permitAll());
		return http.build();
	}
}











/*
Filter - a small checkpoint
Request doesn't go direclty to controller. It passes through many filters one by one.

In Spring Secuirty -
There are many filters like :
	1. CSRF Filter
	2. Authencation Filter
	3. Authroization Filter
	4. Secuirty Context Filter
All together = Secuirty Filter Chain
 */


// Method that takes a secuirty config object and returns security rules for handling requests.
// SecuirtyWebFilterChain - Return Type; This method will return a chain of security rules.
// filterChain - Method Name; Takes ServerHttpSecurity as input and returns SecurityWebFilterChain
// ServerHttpSecurity - Input Parameter; Spring gives this object to configure security. Like a tool to set rules -
// disable CSRF
// allow request
// require authentication

/*
Exists only to disable Spring Security Default behaviour.
When you add spring-boot-starter-security to pom.xml
Spring Security blocks all request by default and shows a login page.
This file turns that off (permitAll) and disales CSRF protection(not needed because you
use JWT, not cookies).
Your real secrity is hanlded by JwtAuthFilter, not Spring Security.
 */
/*
	This securityConfig file is used to override Spring Security default behavior.
	By default Spring Secuirty blocks all requests and enables form-based login.
	In our project, we are using JWT-based authentication, so we don't need that default mechanism.

	This configuration disables CSRF protection and allows all incoming requests,
	so that authentication can be handled seperately using a custom JWT filter.
 */