package br.com.myplanner.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class RestExceptionHendler extends ResponseEntityExceptionHandler{

	@ExceptionHandler(UsuarioException.class)
	private ResponseEntity<RestErrorMessage> usuarioNaoEncontrado(UsuarioException exception) {
		
		RestErrorMessage tratarErro = new RestErrorMessage(HttpStatus.NOT_FOUND,exception.getMessage());
		return ResponseEntity.ok(tratarErro);
	}
	
	@ExceptionHandler(TarefaException.class)
	private ResponseEntity<RestErrorMessage> tarefaNaoEncontrada(TarefaException exception){
		RestErrorMessage tratarErro =   new RestErrorMessage(HttpStatus.NOT_FOUND,exception.getMessage());
		return ResponseEntity.ok(tratarErro);
	}
}
