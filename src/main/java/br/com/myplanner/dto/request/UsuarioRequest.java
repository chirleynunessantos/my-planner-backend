package br.com.myplanner.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record UsuarioRequest(
		String nomecompleto,
		@NotEmpty(message ="Email é um campo obrigatorio") 
		String email,
		String telefone,
		String senha,
		String role
		) {

}
