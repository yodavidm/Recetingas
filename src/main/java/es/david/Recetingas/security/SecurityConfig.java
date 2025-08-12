package es.david.Recetingas.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import es.david.Recetingas.config.JwtAuthFilter;
import es.david.Recetingas.model.Token;
import es.david.Recetingas.repository.TokenRepository;
import lombok.RequiredArgsConstructor;


@EnableWebSecurity
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
	
	private final JwtAuthFilter jwtAuthFilter;
	private final AuthenticationProvider authenticationProvider;
	private final TokenRepository tokenRepository;
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.csrf(AbstractHttpConfigurer::disable)
			.authorizeHttpRequests(auth->auth
					.requestMatchers("/api/auth/**")
						.permitAll()
						.anyRequest()
						.authenticated()
					)
			.sessionManagement(se -> se.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
			.authenticationProvider(authenticationProvider)
			.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
			.logout(lg -> lg.logoutUrl("/api/auth/logout")
						.addLogoutHandler((request,response,authentication) -> {
							final var authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
							logout(authHeader);
						})
						.logoutSuccessHandler((request,response,authentication) -> SecurityContextHolder.clearContext())
					);
		
		return http.build();
			
	}
	
	private void logout(final String token) {
		if(token==null || !token.startsWith("Bearer ")) {
			throw new IllegalArgumentException("Invalid token");
		}
		
		final String jwtToken = token.substring(7);
		final Token foundToken = tokenRepository.findByToken(jwtToken)
				.orElseThrow(() -> new IllegalArgumentException("Invalid Token"));
		foundToken.setExpired(true);
		foundToken.setRevoked(true);
		
		tokenRepository.save(foundToken);
	}

	
}
