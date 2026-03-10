package br.com.myplanner.dto.request;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import br.com.myplanner.model.genericos.Frequencia;

public record MetasRequest(
		 String titulo ,		
		 String descricao,		
		 String categoria,	
		 @JsonFormat(pattern = "yyyy-mm-dd")
		 LocalDate dataInicio,			
		 @JsonFormat(pattern = "yyyy-mm-dd")
		 LocalDate dataPrazo,			
		 Frequencia frequencia
		
		) {

}
