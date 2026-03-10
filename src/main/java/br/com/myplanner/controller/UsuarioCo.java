package br.com.myplanner.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.myplanner.dto.request.UsuarioRequest;
import br.com.myplanner.dto.response.UsuarioResponse;
import br.com.myplanner.exceptions.UsuarioException;
import br.com.myplanner.mapper.UsuarioMapper;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.service.UsuarioSe;
@RestController
@RequestMapping("/usuarios")
public class UsuarioCo {

	@Autowired
	UsuarioSe usuarioSe;
	@Autowired
	UsuarioMapper mapper;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@PostMapping
	public ResponseEntity salvar(@RequestBody UsuarioRequest request){		
		var senha = passwordEncoder.encode(request.senha());
		
		Usuario usuario = mapper.paraUsuario(request);
		usuario.setSenha(senha);
		usuarioSe.salvar(usuario);
		return ResponseEntity.status(HttpStatusCode.valueOf(201)).build();	
	}		
	
	@PutMapping("/{id}")
	public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @RequestBody UsuarioRequest request) {	
		Usuario usuario = mapper.paraUsuario(request);
		usuarioSe.atualizar(id,usuario);
	return ResponseEntity.status(HttpStatusCode.valueOf(200)).build(); //ok
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity buscar(@PathVariable String id) {	
		Usuario usuario = usuarioSe.buscar(Long.parseLong(id));
			   
		UsuarioResponse response  = mapper.paraUsuarioResponse(usuario);
	return ResponseEntity.ok(response);
	
	}

	@GetMapping	
	public ResponseEntity<List<UsuarioResponse>> listar() {		
			List<Usuario> usuarios = usuarioSe.listar();
			List<UsuarioResponse> response = mapper.paraListaUsuarioResponse(usuarios);
		return ResponseEntity.ok(response);
		
	}
	
	@DeleteMapping(path = "/{id}")
	public ResponseEntity delete(@PathVariable String id) {
		usuarioSe.delete(Long.parseLong(id));
		
		return ResponseEntity.status(HttpStatusCode.valueOf(204)).build(); // retorno de sucesso sem conteudo
	}
}
