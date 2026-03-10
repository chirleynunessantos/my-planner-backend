package br.com.myplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.myplanner.dto.request.MetasRequest;
import br.com.myplanner.dto.response.MetasResponse;
import br.com.myplanner.mapper.MetasMapper;
import br.com.myplanner.model.meta.Metas;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.service.MetasService;
import br.com.myplanner.service.UsuarioSe;

@RestController
@RequestMapping("/metas")
public class MetasCo {

	@Autowired
	MetasService service;

	@Autowired
	MetasMapper mapper;

	@Autowired
	UsuarioSe serviceUsuario;

	@PostMapping
	public ResponseEntity<MetasResponse> salvar(@RequestBody MetasRequest request) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		Usuario usuario = serviceUsuario.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario Não encontrado"));

		Metas metas = mapper.paraMetas(request);
		metas.setUsuario(usuario);

		service.salvar(metas);

		return ResponseEntity.ok().build();
	}
	
	@PutMapping
	public ResponseEntity<MetasResponse> alterar(@RequestBody MetasRequest request) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();

		Usuario usuario = serviceUsuario.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario Não encontrado"));

		Metas metas = mapper.paraMetas(request);
		metas.setUsuario(usuario);

		service.alterar(metas);

		return ResponseEntity.ok().build();
	}
	

	@GetMapping("/{id}")
	public ResponseEntity<MetasResponse> buscar(@PathVariable String id) {

		Metas metas = service.buscar(Long.valueOf(id));
		MetasResponse response = mapper.paraMetasResponse(metas);
		
		return ResponseEntity.ok(response);
	}

	@GetMapping()
	public ResponseEntity<List<MetasResponse>> listar() {

		List<Metas> metas = service.listar();
		List<MetasResponse> listaMetasresponse = mapper.paraListaMetasResponse(metas);
		
		return ResponseEntity.ok(listaMetasresponse);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity delete(@PathVariable String id) {

		service.delete(Long.valueOf(id));
		
		return ResponseEntity.ok().build();
	}

}
