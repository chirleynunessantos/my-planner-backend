package br.com.myplanner.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.myplanner.model.genericos.Frequencia;

public record HabitoRequest(

		String nome,

		String descricao,

		Frequencia frequenciaTipo, 
		
		int meta_valor,
		@JsonFormat(pattern = "yyyy-mm-dd")
		LocalDate dataCriacao,

		boolean ativo

) {

}
