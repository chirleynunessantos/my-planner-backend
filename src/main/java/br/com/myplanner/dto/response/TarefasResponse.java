package br.com.myplanner.dto.response;

import java.time.LocalDate;

import org.antlr.v4.runtime.misc.NotNull;

import br.com.myplanner.model.tarefa.Prioridade;

public record TarefasResponse(
		Long id,
		
		String titulo,
		
		String descricao,

		Prioridade prioridade,

		LocalDate prazo) {

}
