package br.com.myplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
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

import br.com.myplanner.dto.request.TarefaRequestDTO;
import br.com.myplanner.dto.response.TarefasResponse;
import br.com.myplanner.mapper.TarefaMapper;
import br.com.myplanner.model.tarefa.Tarefas;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.service.TarefasSe;
import br.com.myplanner.service.UsuarioSe;

@RestController
@RequestMapping("/tarefas")
public class TarefasCo {

	@Autowired
	TarefasSe tarefasSe;
	@Autowired
	TarefaMapper mapper;
	@Autowired
	UsuarioSe usuarioSe;

	@PostMapping
	public ResponseEntity<TarefasResponse> salvar(@RequestBody TarefaRequestDTO requestDTO) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		
		Usuario usuario = usuarioSe.findByEmail(email)
				.orElseThrow(() -> new UsernameNotFoundException("Usuario nçao encontrado"));
		Tarefas tarefa = mapper.paraTarefaRequest(requestDTO);
		tarefa.setUsuario(usuario);
		tarefasSe.salvarTarefa(tarefa);
		TarefasResponse response = mapper.paraTarefaResponse(tarefa);

		return ResponseEntity.ok(response);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TarefasResponse> atualizar(
	    @PathVariable Long id, 
	    @RequestBody TarefaRequestDTO dto
	) {
	    TarefasResponse response = tarefasSe.atualizar(id, dto);
	    return ResponseEntity.ok(response);
	}
	
	
	@GetMapping
	public ResponseEntity<List<TarefasResponse>> listar() {		
		List<Tarefas> tarefas =  tarefasSe.listar();
		
		List<TarefasResponse> response = mapper.paraListaTarefaResponse(tarefas);
		
		return ResponseEntity.ok(response);
	}
	
	@GetMapping(path = "/{id}")
	public ResponseEntity<TarefasResponse> buscar(@PathVariable Long id) {		
		Tarefas tarefas =  tarefasSe.buscar(id);
		TarefasResponse response = mapper.paraTarefaResponse(tarefas);
		return ResponseEntity.ok(response);
	}
	

	@DeleteMapping(path = "/{id}")
	public ResponseEntity deletar(@PathVariable Long id) {
		tarefasSe.delete(id);
		return ResponseEntity.status(HttpStatusCode.valueOf(204)).build();
	}

}
