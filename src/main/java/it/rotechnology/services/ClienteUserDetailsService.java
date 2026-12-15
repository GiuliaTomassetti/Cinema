package it.rotechnology.services;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import it.rotechnology.entities.Cliente;
import it.rotechnology.repositories.ClienteRepository;

@Service
public class ClienteUserDetailsService implements UserDetailsService {

	private final ClienteRepository clienteRepository;

	public ClienteUserDetailsService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public UserDetails loadUserByUsername(String email) {
		Cliente cliente = clienteRepository.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Cliente non trovato"));

		return User.withUsername(cliente.getEmail()).password(cliente.getPassword())
				.roles(cliente.getRuolo().getNome().name()).build();
	}
}