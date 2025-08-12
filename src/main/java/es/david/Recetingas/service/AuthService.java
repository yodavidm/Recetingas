package es.david.Recetingas.service;

import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import es.david.Recetingas.model.Token;
import es.david.Recetingas.model.Token.TokenType;
import es.david.Recetingas.model.User;
import es.david.Recetingas.repository.TokenRepository;
import es.david.Recetingas.repository.UsuarioRepo;
import es.david.Recetingas.request.LoginRequest;
import es.david.Recetingas.request.RegisterRequest;
import es.david.Recetingas.response.TokenResponse;
import io.micrometer.common.lang.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

	private final UsuarioRepo usuarioRepo;
	private final TokenRepository tokenRepository;
	private final PasswordEncoder passwordEncoder;
	private final JwtService jwtService;
	private final AuthenticationManager authenticationManager;

	public TokenResponse register(RegisterRequest request) {
		User user = User.builder().username(request.username()).correo(request.correo())
				.password(passwordEncoder.encode(request.password())).build();

		User savedUser = usuarioRepo.save(user);
		String jwtToken = jwtService.generateToken(user);
		String refreshToken = jwtService.generateRefreshToken(user);
		saveUserToken(savedUser, jwtToken);

		return new TokenResponse(jwtToken, refreshToken);

	}

	public TokenResponse login(LoginRequest request) {
		authenticationManager.authenticate(
				
				new UsernamePasswordAuthenticationToken(
						request.username(), 
						request.password()
						));
		User user = usuarioRepo.findByUsername(request.username())
				.orElseThrow();
		
		var jwtToken = jwtService.generateToken(user);
		var refreshToken = jwtService.generateRefreshToken(user);
		revokeAllUserTokens(user);
		saveUserToken(user, jwtToken);
		
		return new TokenResponse(jwtToken, refreshToken);

	}
	
	private void revokeAllUserTokens(final User user) {
		final List<Token> validUserTokens = tokenRepository
				.findAllValidTokenByUser(user.getId());
		if(!validUserTokens.isEmpty()) {
			for(final Token token : validUserTokens) {
				token.setExpired(true);
				token.setRevoked(true);
			}
			tokenRepository.saveAll(validUserTokens);
		}
	}

	private void saveUserToken(User user, String jwtToken) {
		var token = Token.builder().user(user).token(jwtToken).tokenType(TokenType.BEARER).expired(false).revoked(false)
				.build();

		tokenRepository.save(token);
	}
	
	public TokenResponse refreshToken(final String authHeader) {
		if(authHeader == null || authHeader.startsWith("Bearer ")) {
			throw new IllegalArgumentException("Invalid Bearer Token");
		}
		final String refreshToken = authHeader.substring(7);
		final String userName = jwtService.extractUsername(refreshToken);
		
		if(userName == null) {
			throw new IllegalArgumentException("Invalid Refresh Token");
		}
		
		final User user = usuarioRepo.findByUsername(userName)
				.orElseThrow(() -> new UsernameNotFoundException(userName));
		
		if(!jwtService.isTokenValid(refreshToken,user)) {
			throw new IllegalArgumentException("Invalid Refresh Token");
		}
		
		final String accessToken = jwtService.generateToken(user);
		revokeAllUserTokens(user);
		saveUserToken(user, accessToken);
		
		return new TokenResponse(accessToken,refreshToken);
		}

}
