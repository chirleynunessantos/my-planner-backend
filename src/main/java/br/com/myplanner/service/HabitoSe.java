package br.com.myplanner.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.myplanner.model.habito.Habito;
import br.com.myplanner.repository.HabitoRepository;

@Service
public class HabitoSe  {
	@Autowired
	HabitoRepository repository;

	
	public void salvar(Habito t) {
		repository.save(t);
	}

	
	public Habito buscar(Long id) {		
		return repository.findById(id).orElseThrow(()-> new RuntimeException("Não encontrado"));
	}

	
	public List<Habito> listar() {
		return repository.findAll();
	}

	
	public void delete(Long id) {
		repository.deleteById(id);
	}

	
	public void atualizar(Habito habito) {
		delete(habito.getId());
		salvar(habito);
		
	}

}
