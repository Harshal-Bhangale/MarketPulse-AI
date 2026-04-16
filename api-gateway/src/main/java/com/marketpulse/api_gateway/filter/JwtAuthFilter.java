package com.marketpulse.api_gateway.filter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import com.marketpulse.api_gateway.util.JwtUtil;

import reactor.core.publisher.Mono;

@Component

public class JwtAuthFilter implements GlobalFilter {
	
	private static final Logger log = LoggerFactory.getLogger(JwtAuthFilter.class);
	
	private final JwtUtil jwtUtil;
	
	public JwtAuthFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
		log.info("JwtAuthFilter Loaded Successfully");
	}
	
	@Override

	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		String path = exchange.getRequest().getURI().getPath();
		log.debug("Incoming request: {}", path);

		// Are you going to register or loing? No ID Needed.
		if (path.equals("/auth/register") || path.equals("/auth/login")) {
			log.info("Public endpoint: {}", path);
			return chain.filter(exchange);
		}


		if (path.startsWith("/auth/delete")) {
			log.warn("External access to internal endpoint blocked: {}", path);
			exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
			return exchange.getResponse().setComplete();
		}

		if (HttpMethod.OPTIONS.equals(exchange.getRequest().getMethod())) {
			log.info("CORS preflight bypass");
			return chain.filter(exchange);
		}


		String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

		if (authHeader == null || !authHeader.startsWith("Bearer ")) {
			log.warn("Unauthorized request → Missing token: {}", path);
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
		
		String token = authHeader.substring(7);
		
		try {
			// Is you ID Card Real or Fake?
			Claims claims = jwtUtil.validateToken(token);
			
			String username = claims.getSubject();
			String role = claims.get("role", String.class);
			
			log.info("Valid JWT → User: {}, Role: {}", username, role);
			
			ServerHttpRequest modifiedRequest = exchange.getRequest()	     // Gets the Original incoming request
					.mutate() 	// Create a builder to modify the request Because request is immutable(can't change directly); So create a modified copy                
					.header("X-USERNAME", username).header("X-ROLE", role)	// Add another custom headers; Used by Microservices to identify user
					.build(); // Finalize new request
		
			// Replace the old request with modified request.
			return chain.filter(exchange.mutate().request(modifiedRequest).build());

		} catch (JwtException e) {
			log.error("JWT validation failed for path: {} → {}", path, e.getMessage(), e);
			exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
			return exchange.getResponse().setComplete();
		}
	}
}

/*
JwtAuthFilter is a custom security filter in the API Gateway that
runs on every request.
It checks 5 things in order — lets public endpoints (/auth/login, /auth/register)
pass freely, blocks internal endpoints (/auth/delete),
allows browser CORS preflight (OPTIONS), rejects requests with no token (401),
and validates the JWT token signature and expiry.
If the token is valid, it extracts the username and role from the token and
injects them as X-USERNAME and X-ROLE headers into the request
before forwarding it to the correct service — so downstream services never need
to touch the JWT themselves.
If anything fails, it returns 401 Unauthorized and stops the request right there.
 */

//Why Use GlobalFilter - TO run our custom logic for every request to the Gateway.
//We want to apply logic to ALL routes(all API's)
//GatewayFilter -> Specific Route

//This method is already defined in the GlobalFilter interface that's why.

// This method works async(non-blocking) and doesn't return

// Are you trying to access an internal area?
// This door is for staff only. You cannot enter. 403 Forbidden.


// Is this a Browser Asking permission first?
// Ohh, you are just asking if you are allowed to come in? Yes you can, go ahead.

// Do you have an ID Card?
// Show me your ID Card. No card. 401 Authorized.

// So that downstream services(microservices) can know : Who is the user and What is the role. Without re-validating JWT again.


/*
Request arrives at Gateway
	|
JwtAuthFilter
	|
 	|--	/auth/login or /auth/register? --> Lets pass
 	|--	/auth/delete? --> Forbidden 403 Block
 	|-- Options Method? --> Lets pass
 	|-- No Authorization header? --> Block 401
 	|-- Token invalid or expired? --> Block 401`
 	|-- Token Valid? --> Add Headers and Let it Pas
 	|-- Token Valid
 			|
 		Add X-USERNAME + X-ROLE to request
 			|
 		Forward to correct service.
 */