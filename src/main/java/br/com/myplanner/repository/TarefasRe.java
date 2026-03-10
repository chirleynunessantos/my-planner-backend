package br.com.myplanner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.myplanner.model.tarefa.Tarefas;

@Repository
public interface TarefasRe extends JpaRepository<Tarefas, Long> {

}
