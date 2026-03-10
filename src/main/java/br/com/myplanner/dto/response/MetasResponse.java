package br.com.myplanner.dto.response;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.myplanner.model.genericos.Frequencia;

public record MetasResponse(
		
		 String titulo ,		
		 String descricao,		
		 String categoria,	
		
		 LocalDate dataInicio,			
		 LocalDate dataPrazo,			
		 Frequencia frequencia
		) {

}
