package br.com.myplanner.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.myplanner.dto.request.RegistroHabitoRequest;
import br.com.myplanner.model.habito.Habito;
import br.com.myplanner.model.habito.RegistroHabito;
import br.com.myplanner.repository.HabitoRepository;
import br.com.myplanner.repository.RegistroHabitoRepository;

@Service
public class RegistroHabitoSe  {

	@Autowired
	RegistroHabitoRepository repository;
	
	HabitoRepository habitoRepository;
	

	public void salvar(RegistroHabitoRequest registro) {
	
		Habito habito = habitoRepository.getById(registro.habitoId());
		RegistroHabito registroHabito = new RegistroHabito();
		registroHabito.setHabito(habito);
		registroHabito.setStatus(registro.concluido());
		registroHabito.setData_ralizacao(registro.data());
		
		repository.save(registroHabito);	
	}

	
	public RegistroHabito buscar(Long id) {
		return repository.getById(id);
	}

	
	public List<RegistroHabito> listar() {
		return repository.findAll();
	}

	
	public void delete(Long id) {
		repository.deleteById(id);
	}

	
	public void atualizar(RegistroHabito id, RegistroHabito registro) {
		repository.delete(registro);
		
	}

}
