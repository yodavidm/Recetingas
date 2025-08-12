package es.david.Recetingas.service;

import java.util.Date;
import java.util.Map;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import es.david.Recetingas.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	@Value("${jwt.secret-key}")
	private String secretKey;
	
	@Value("${jwt.expiration}")
	private long jwtExpiration;
	
	@Value("${jwt.refresh-token}")
	private long refreshExpiration;
	
	public String generateToken(final User user) {
		return buildToken(user,jwtExpiration);
	}
	
	public String generateRefreshToken(final User user) {
		return buildToken(user,refreshExpiration);
	}
	
	private String buildToken(final User user, final long expiration) {
		return Jwts.builder()
				.id(user.getId().toString())
				.claims(Map.of("name",user.getUsername()))
				.subject(user.getUsername()) //podria usar correo, pero prefiero login con nombre
				.issuedAt(new Date(System.currentTimeMillis()))
				.expiration(new Date(System.currentTimeMillis() + expiration))
				.signWith(getSignInKey())
				.compact();
				
	}
	
	private SecretKey getSignInKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String extractUsername(final String token) {
		final Claims jwtToken = Jwts.parser()
				.verifyWith(getSignInKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
		
		return jwtToken.getSubject();
		}
	
	public boolean isTokenValid(final String token,final User user) {
		final String username = extractUsername(token);
		return (username.equals(user.getUsername()) && !isTokenExpired(token));
	}
	
	public boolean isTokenExpired(final String token) {
		return extractExpiration(token).before(new Date());
	}
	
	public Date extractExpiration(final String token) {
		final Claims jwtToken = Jwts.parser()
				.verifyWith(getSignInKey())
				.build()
				.parseSignedClaims(token)
				.getPayload();
		
		return jwtToken.getExpiration();
	}

}
