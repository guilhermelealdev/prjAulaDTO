package com.nutsolver.demo.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutsolver.demo.entities.Usuario;
import com.nutsolver.demo.entities.UsuarioResponseDto;
import com.nutsolver.demo.repositories.UsuarioRepository;

@Service
public class UsuarioService {

	private UsuarioRepository usuarioRepository;

	@Autowired
	public UsuarioService(UsuarioRepository usuarioRepository) {
		this.usuarioRepository = usuarioRepository;
	}

	public Usuario salvarUsuario(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}

	public void deletarUsuario(Long idUsuario) {
		usuarioRepository.deleteById(idUsuario);
	}

	public Usuario getUsuarioById(Long idUsuario) {
		return usuarioRepository.findById(idUsuario).orElse(null);
	}

	public List<UsuarioResponseDto> listAllUsuarios() {
		return usuarioRepository.findAll().stream()
				.map(Usuario -> new UsuarioResponseDto(Usuario.getIdUsuario(), Usuario.getNome(), Usuario.getEmail()))
				.collect(Collectors.toList());
	}

}
