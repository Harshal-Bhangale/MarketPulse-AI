package com.marketpulse.api_gateway.util;

import java.nio.charset.StandardCharsets;
import java.security.Key;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private static final Logger log = LoggerFactory.getLogger(JwtUtil.class);

	@Value("${jwt.secret}")
	private String secret;

	private Key getKey() {
		return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}


	public Claims validateToken(String token) {
		log.debug("Validating token");
		return Jwts.parserBuilder()	
				.setSigningKey(getKey())	
				.build()	
				.parseClaimsJws(token) 	
				.getBody();	
	}	
}






/*
 *Problem  --> JWT logic will be written inside filter; Code becomes messy; Hard to reuse
 *Solution --> We create a separate class: All JWT logic in one place.
 *	JWT related operations --> Creating, Validating, Extracting data from tokens.
 */



// Secret(String) --> Convert to Bytes --> Convert to key(Not String) --> Use in JWT
/*
Secret String is converted into bytes, and then those bytes are used to create a cryptographic
key object using hmacShaKey(), which is suitable for HMAC SHA algorithms used in JWT.
 */


/*
This method checks if the JWT token is valid and returns the data inside it(claims)
Claims = data inside JWT Token
 */
	
// Token --> Parser Created --> Verify using secret key --> Check signature --> Check expiry --> Extract data (claims)

//Creates a JWT parser
//Use this secret key to verify token
//Finalize parser configuration
//Validate and decode the token
//Extract the payload (claims)
