package es.david.Recetingas.service;

import org.springframework.stereotype.Service;

import es.david.Recetingas.repository.UsuarioRepo;

@Service
public class UsuarioService {
	
	private UsuarioRepo usuarioRepo;
	
	public UsuarioService(UsuarioRepo usuarioRepo) {
		this.usuarioRepo = usuarioRepo;
	}
	
}
