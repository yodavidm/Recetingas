package es.david.Recetingas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import es.david.Recetingas.request.LoginRequest;
import es.david.Recetingas.request.RegisterRequest;
import es.david.Recetingas.response.TokenResponse;
import es.david.Recetingas.service.AuthService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {
	
	@Autowired
	private AuthService service;
	
	@PostMapping("/register")
	public ResponseEntity<TokenResponse> register(@RequestBody RegisterRequest request){
		final TokenResponse token = service.register(request);
		return ResponseEntity.ok(token);
	}
	
	@PostMapping("/login")
	public ResponseEntity<TokenResponse> authenticate(@RequestBody final LoginRequest request){
		final TokenResponse token = service.login(request);
		return ResponseEntity.ok(token);
	}
	
	@PostMapping("/refresh")
	public TokenResponse refreshToken(@RequestHeader(HttpHeaders.AUTHORIZATION) final String authHeader) {
		return service.refreshToken(authHeader);
	}
}
