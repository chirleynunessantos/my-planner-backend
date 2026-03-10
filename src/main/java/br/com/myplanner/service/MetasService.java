package br.com.myplanner.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.myplanner.model.meta.Metas;
import br.com.myplanner.repository.MetasRepository;

@Service
public class MetasService {

	@Autowired
	MetasRepository repository;
	
	public void salvar(Metas metas) {
		repository.save(metas);
	}

	public void delete(Long id) {
		repository.deleteById(id);		
	}

	public Metas buscar(Long id) {		
		return repository.getById(id);
	}

	public List<Metas> listar() {
	
		return repository.findAll();
	}

	public void alterar(Metas metas) {
		delete(metas.getId());
		salvar(metas);
		
	}
	
}
