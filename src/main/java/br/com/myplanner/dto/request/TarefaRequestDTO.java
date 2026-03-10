package br.com.myplanner.dto.request;

import java.time.LocalDate;

import org.antlr.v4.runtime.misc.NotNull;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.myplanner.model.tarefa.Prioridade;

public record TarefaRequestDTO(
		String titulo,
		 String descricao,
	     Prioridade prioridade,
	     @JsonFormat(pattern = "yyyy-MM-dd")
	    LocalDate prazo
		) {

}
