package br.com.myplanner.service;

import java.util.List;

public interface CrudGenerico<T> {

	public void salvar(T t);
	
	public T buscar(Long id);
	
	public  List<T> listar();
	
	public void delete(Long id);
	
	public void atualizar(T id, T usuario);
}
