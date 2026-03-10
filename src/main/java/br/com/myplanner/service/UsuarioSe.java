package br.com.myplanner.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import br.com.myplanner.exceptions.UsuarioException;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.repository.UsuarioRe;

@Service
public class UsuarioSe {
	@Autowired
	UsuarioRe usuarioRe;
	
	public void salvar(Usuario usuario) {
		usuarioRe.save(usuario);
	}
	
	public Usuario buscar(Long id) {
		return usuarioRe.findById(id).orElseThrow(()-> new UsuarioException("Usuario não encontrado"));
	}
	
	public  List<Usuario> listar() {
		return usuarioRe.findAll();
	}
	
	public void delete(Long id) {
		usuarioRe.deleteById(id);
	}	


	public void atualizar(Long id, Usuario usuario) {
		usuario.setId(id);
		usuarioRe.save(usuario);
		
	}

	public Optional<Usuario> findByEmail(String email) {
		Optional<Usuario> usuario = usuarioRe.findByEmail(email);
		return usuario;
	}

	
	 
}
