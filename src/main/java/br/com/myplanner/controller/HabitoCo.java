package br.com.myplanner.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.myplanner.dto.request.HabitoRequest;
import br.com.myplanner.dto.response.HabitosResponse;
import br.com.myplanner.exceptions.UsuarioException;
import br.com.myplanner.mapper.HabitoMapper;
import br.com.myplanner.model.habito.Habito;
import br.com.myplanner.model.usuario.Usuario;
import br.com.myplanner.service.HabitoSe;
import br.com.myplanner.service.UsuarioSe;

@RestController
@RequestMapping("/habitos")
public class HabitoCo {

	
	final UsuarioSe usuarioService;
	
	final HabitoSe habitoSe;
	final HabitoMapper mapper;
	
	public HabitoCo(UsuarioSe usuarioService,HabitoSe habitoSe,  HabitoMapper mapper) {
		this.usuarioService = usuarioService;
		this.habitoSe =habitoSe;
		this.mapper = mapper;
	}
	

	@PostMapping
	public ResponseEntity salvar(@RequestBody HabitoRequest requestDTO) {

		String email = SecurityContextHolder.getContext().getAuthentication().getName();
		Usuario usuario = usuarioService.findByEmail(email)
				.orElseThrow(() -> new UsuarioException("Usuario não encontrado"));

		Habito habito = mapper.paraHabito(requestDTO);

		habitoSe.salvar(habito);

		return ResponseEntity.ok().build();
	}

	@GetMapping("/{id}")
	public ResponseEntity<HabitosResponse> buscar(@PathVariable String id) {

		Habito habito = habitoSe.buscar(Long.valueOf(id));
		HabitosResponse response = mapper.paraHabitosResponse(habito);

		return ResponseEntity.ok(response);
	}

	@GetMapping()
	public ResponseEntity<List<HabitosResponse>> listar() {

		List<Habito> habito = habitoSe.listar();

		List<HabitosResponse> response = mapper.paraLisHabitosResponse(habito);

		return ResponseEntity.ok(response);

	}

	@DeleteMapping("/{id}")
	public ResponseEntity<HabitosResponse> delete(@PathVariable String id) {

		habitoSe.delete(Long.valueOf(id));

		return ResponseEntity.ok().build();
	}
}
