package it.rotechnology.services;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

	private final AuthenticationManager authenticationManager;
	private final JwtEncoder jwtEncoder;
	
	public AuthService(AuthenticationManager authenticationManager, JwtEncoder jwtEncoder) {
		this.authenticationManager = authenticationManager;
		this.jwtEncoder = jwtEncoder;
	}
	
	public String login(String email, String password) {
		Authentication utente = authenticationManager.authenticate(UsernamePasswordAuthenticationToken
				.unauthenticated(email, password));
		
		List<String> ruoli = utente.getAuthorities().stream()
				.map(GrantedAuthority :: getAuthority)
				.toList();
		
		Instant adesso = Instant.now();
		
		JwtClaimsSet claims = JwtClaimsSet.builder()
				.subject(utente.getName())
				.issuedAt(adesso)
				.expiresAt(adesso.plus(15, ChronoUnit.MINUTES))
				.claim("ruoli", ruoli)
				.build();
		
		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
		
		return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}
	
	
}
