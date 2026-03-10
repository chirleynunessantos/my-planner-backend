package br.com.myplanner.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.myplanner.dto.request.LoginRequest;
import br.com.myplanner.dto.response.TokenResponse;
import br.com.myplanner.infra.TokenService;
import br.com.myplanner.model.usuario.Usuario;

@RequestMapping("/login")
@Controller
public class LoginCo {

	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	TokenService tokenService;
	
	@PostMapping
	public ResponseEntity<TokenResponse> login(@RequestBody LoginRequest request){
		
		var authentication = new UsernamePasswordAuthenticationToken(request.email(),request.senha());
		var auth = authenticationManager.authenticate(authentication);
		
		var token = tokenService.criarToken((Usuario)auth.getPrincipal());
		TokenResponse tokenResponse = new TokenResponse(token);
		return ResponseEntity.ok(tokenResponse);
	}
}
