package br.com.myplanner.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import br.com.myplanner.dto.request.TarefaRequestDTO;
import br.com.myplanner.dto.response.TarefasResponse;
import br.com.myplanner.exceptions.TarefaException;
import br.com.myplanner.mapper.TarefaMapper;
import br.com.myplanner.model.tarefa.Tarefas;
import br.com.myplanner.repository.TarefasRe;
import jakarta.persistence.EntityNotFoundException;

@Service
public class TarefasSe {
	@Autowired
	TarefaMapper mapper;
	TarefasRe tarefasRe;
	
	public TarefasSe(TarefasRe repository) {
		this.tarefasRe = repository;
	}
	
	public void salvarTarefa(Tarefas tarefas) {
		tarefasRe.save(tarefas);
	}
	
	
	public Tarefas buscar(Long id) {
		return tarefasRe.findById(id).orElseThrow(()-> new TarefaException("Usuario não encontrado"));
	}
	
	public  List<Tarefas> listar() {
		 List<Tarefas>  lista =  tarefasRe.findAll();
		return lista;
		}
	
	public void delete(Long id) {
		tarefasRe.deleteById(id);
	}	


	public TarefasResponse atualizar(Long id, TarefaRequestDTO dto) {
	    // 1. Pega o e-mail do usuário logado
	    String email = SecurityContextHolder.getContext().getAuthentication().getName();

	    // 2. Busca a tarefa e verifica se ela pertence ao usuário
	    Tarefas tarefa = tarefasRe.findById(id)
	            .orElseThrow(() -> new EntityNotFoundException("Tarefa não encontrada"));

	    if (!tarefa.getUsuario().getEmail().equals(email)) {
	        throw new org.springframework.security.access.AccessDeniedException("Você não tem permissão para alterar esta tarefa");
	    }

	    // 3. Atualiza os campos (pode usar o Mapper ou set manual)
	    if (dto.descricao() != null) tarefa.setDescricao(dto.descricao());
	    if (dto.prioridade() != null) tarefa.setPrioridade(dto.prioridade());
	  //  if (dto.status() != null) tarefa.setStatus(dto.status());
	    if (dto.prazo() != null) tarefa.setPrazo(dto.prazo());

	    return mapper.paraTarefaResponse(tarefa);
	}

	
}
