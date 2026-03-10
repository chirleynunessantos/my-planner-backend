package br.com.myplanner.dto.request;

import java.time.LocalDate;

public record RegistroHabitoRequest(
		Long habitoId,
	    LocalDate data,
	    boolean concluido) {

}
