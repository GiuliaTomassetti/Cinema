package it.rotechnology.security;

import jakarta.servlet.DispatcherType;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		String[] risorseGestite = { "/api/film", "/api/film/**", "/api/generi", "/api/generi/**", "/api/sale",
				"/api/sale/**", "/api/proiezioni", "/api/proiezioni/**" };

		http.csrf(csrf -> csrf.ignoringRequestMatchers("/api/clienti", "/api/auth/login"))
				.authorizeHttpRequests(auth -> auth.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()

						.requestMatchers(HttpMethod.POST, "/api/auth/login").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/film", "/api/film/**").permitAll()
						.requestMatchers(HttpMethod.POST, "/api/clienti").permitAll()

						.requestMatchers(HttpMethod.GET, "/api/prenotazioni/mie").hasAnyRole("CLIENTE", "ADMIN")
						.requestMatchers(HttpMethod.POST, "/api/prenotazioni").hasAnyRole("CLIENTE", "ADMIN")
						.requestMatchers(HttpMethod.PUT, "/api/prenotazioni/{id}").hasAnyRole("CLIENTE", "ADMIN")
						.requestMatchers(HttpMethod.PATCH, "/api/prenotazioni/*/annulla").hasAnyRole("CLIENTE", "ADMIN")

						.requestMatchers("/api/clienti", "/api/clienti/**").hasRole("ADMIN")
						.requestMatchers("/api/prenotazioni", "/api/prenotazioni/**").hasRole("ADMIN")

						.requestMatchers(HttpMethod.POST, risorseGestite).hasRole("ADMIN")
						.requestMatchers(HttpMethod.PUT, risorseGestite).hasRole("ADMIN")
						.requestMatchers(HttpMethod.DELETE, risorseGestite).hasRole("ADMIN")

						.anyRequest().authenticated())
				.oauth2ResourceServer(
						oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())));
		http.cors(withDefaults());

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);
		return new ProviderManager(provider);
	}

	private JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtGrantedAuthoritiesConverter ruoliConverter = new JwtGrantedAuthoritiesConverter();
		ruoliConverter.setAuthoritiesClaimName("ruoli");
		ruoliConverter.setAuthorityPrefix("");

		JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
		converter.setJwtGrantedAuthoritiesConverter(ruoliConverter);
		return converter;
	}
	
	@Bean
	UrlBasedCorsConfigurationSource corsConfigurationSource() {
		
		CorsConfiguration cors = new CorsConfiguration();
		cors.setAllowedOrigins(List.of("http://localhost:4200"));
		cors.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE"));
		cors.setAllowedHeaders(List.of("Content-Type", "Authorization"));
		
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/api/**", cors);
		return source;
	}
	
	
	
}